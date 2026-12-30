package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.FotoResponse;
import com.desiena.concesionaria.entity.FotoVehiculo;
import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.exception.ConflictoException;
import com.desiena.concesionaria.exception.RecursoNoEncontradoException;
import com.desiena.concesionaria.repository.FotoVehiculoRepository;
import com.desiena.concesionaria.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/** Fotos de vehículos (HU-14). Por ahora se guardan en una carpeta local. */
@Slf4j
@Service
@RequiredArgsConstructor
public class FotoService {

    private final VehiculoRepository vehiculoRepository;
    private final FotoVehiculoRepository fotoRepository;

    @Value("${app.fotos.directorio}")
    private String directorio;

    @Value("${app.fotos.max-por-vehiculo:10}")
    private int maxPorVehiculo;

    @Value("${app.fotos.max-bytes:5242880}")
    private long maxBytes;

    @Transactional
    public FotoResponse subir(Long vehiculoId, MultipartFile archivo) {
        Vehiculo vehiculo = buscarVehiculo(vehiculoId);

        if (archivo == null || archivo.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Tenés que enviar una imagen en el campo 'archivo'");
        }
        long cantidad = fotoRepository.countByVehiculoId(vehiculoId);
        if (cantidad >= maxPorVehiculo) {
            throw new ConflictoException("El vehículo ya tiene el máximo de " + maxPorVehiculo + " fotos");
        }

        byte[] bytes = leerBytes(archivo);
        if (bytes.length > maxBytes) {
            throw new ResponseStatusException(HttpStatus.PAYLOAD_TOO_LARGE,
                    "La foto supera el tamaño máximo de 5 MB");
        }
        String extension = detectarExtension(bytes);
        if (extension == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Formato no permitido: solo se aceptan JPG, PNG o WEBP");
        }

        String nombre = vehiculoId + "-" + UUID.randomUUID() + extension;
        Path carpeta = carpeta();
        try {
            Files.createDirectories(carpeta);
            Files.write(carpeta.resolve(nombre), bytes);
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo guardar la foto", e);
        }

        FotoVehiculo foto = new FotoVehiculo();
        foto.setVehiculo(vehiculo);
        foto.setUrl("/api/publico/fotos/" + nombre);
        List<FotoVehiculo> existentes = fotoRepository.findByVehiculoIdOrderByOrdenAsc(vehiculoId);
        foto.setOrden(existentes.isEmpty() ? 0 : existentes.get(existentes.size() - 1).getOrden() + 1);
        // La primera foto que se sube queda como principal.
        foto.setPrincipal(cantidad == 0);
        return aRespuesta(fotoRepository.save(foto));
    }

    @Transactional(readOnly = true)
    public List<FotoResponse> listar(Long vehiculoId) {
        buscarVehiculo(vehiculoId);
        return fotoRepository.findByVehiculoIdOrderByOrdenAsc(vehiculoId).stream()
                .map(this::aRespuesta)
                .toList();
    }

    @Transactional
    public List<FotoResponse> marcarPrincipal(Long vehiculoId, Long fotoId) {
        FotoVehiculo elegida = buscarFoto(vehiculoId, fotoId);
        List<FotoVehiculo> fotos = fotoRepository.findByVehiculoIdOrderByOrdenAsc(vehiculoId);
        fotos.forEach(f -> f.setPrincipal(f.getId().equals(elegida.getId())));
        return fotos.stream().map(this::aRespuesta).toList();
    }

    /** Recibe la lista de ids en el orden deseado. Debe contener todas las fotos del vehículo, una sola vez. */
    @Transactional
    public List<FotoResponse> reordenar(Long vehiculoId, List<Long> idsEnOrden) {
        buscarVehiculo(vehiculoId);
        List<FotoVehiculo> fotos = fotoRepository.findByVehiculoIdOrderByOrdenAsc(vehiculoId);

        Set<Long> actuales = new HashSet<>();
        fotos.forEach(f -> actuales.add(f.getId()));
        if (idsEnOrden == null || idsEnOrden.size() != actuales.size() || !new HashSet<>(idsEnOrden).equals(actuales)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La lista debe contener todas las fotos del vehículo, una sola vez");
        }

        for (FotoVehiculo f : fotos) {
            f.setOrden(idsEnOrden.indexOf(f.getId()));
        }
        return fotos.stream()
                .sorted(Comparator.comparing(FotoVehiculo::getOrden))
                .map(this::aRespuesta)
                .toList();
    }

    @Transactional
    public void eliminar(Long vehiculoId, Long fotoId) {
        FotoVehiculo foto = buscarFoto(vehiculoId, fotoId);
        boolean eraPrincipal = foto.isPrincipal();
        String nombreArchivo = foto.getUrl().substring(foto.getUrl().lastIndexOf('/') + 1);

        fotoRepository.delete(foto);

        // Si se borró la principal, la siguiente en orden pasa a ser la principal.
        if (eraPrincipal) {
            fotoRepository.findByVehiculoIdOrderByOrdenAsc(vehiculoId).stream()
                    .findFirst()
                    .ifPresent(nueva -> nueva.setPrincipal(true));
        }

        try {
            Files.deleteIfExists(carpeta().resolve(nombreArchivo));
        } catch (IOException e) {
            // La foto ya no figura en la base; si el archivo queda huérfano, no afecta al sistema.
            log.warn("No se pudo borrar el archivo {}", nombreArchivo, e);
        }
    }

    private Vehiculo buscarVehiculo(Long vehiculoId) {
        return vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el vehículo con id " + vehiculoId));
    }

    private FotoVehiculo buscarFoto(Long vehiculoId, Long fotoId) {
        buscarVehiculo(vehiculoId);
        return fotoRepository.findByIdAndVehiculoId(fotoId, vehiculoId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la foto " + fotoId + " en el vehículo " + vehiculoId));
    }

    private Path carpeta() {
        return Path.of(directorio).toAbsolutePath();
    }

    private byte[] leerBytes(MultipartFile archivo) {
        try {
            return archivo.getBytes();
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo leer la foto", e);
        }
    }

    /**
     * Revisa los primeros bytes del archivo (no solo la extensión, que cualquiera puede cambiar).
     * JPG: FF D8 FF. PNG: 89 50 4E 47. WEBP: "RIFF" al inicio y "WEBP" en el byte 8.
     */
    private String detectarExtension(byte[] b) {
        if (b.length >= 3 && (b[0] & 0xFF) == 0xFF && (b[1] & 0xFF) == 0xD8 && (b[2] & 0xFF) == 0xFF) {
            return ".jpg";
        }
        if (b.length >= 4 && (b[0] & 0xFF) == 0x89 && b[1] == 0x50 && b[2] == 0x4E && b[3] == 0x47) {
            return ".png";
        }
        if (b.length >= 12 && new String(b, 0, 4).equals("RIFF") && new String(b, 8, 4).equals("WEBP")) {
            return ".webp";
        }
        return null;
    }

    private FotoResponse aRespuesta(FotoVehiculo f) {
        return new FotoResponse(f.getId(), f.getUrl(), f.getOrden(), f.isPrincipal());
    }
}
