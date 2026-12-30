package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.FotoResponse;
import com.desiena.concesionaria.dto.VehiculoFichaResponse;
import com.desiena.concesionaria.entity.FotoVehiculo;
import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.exception.RecursoNoEncontradoException;
import com.desiena.concesionaria.repository.FotoVehiculoRepository;
import com.desiena.concesionaria.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Ficha pública de un vehículo (HU-03). Solo se muestra si está publicado y no vendido. */
@Service
@RequiredArgsConstructor
public class FichaService {

    private final VehiculoRepository vehiculoRepository;
    private final FotoVehiculoRepository fotoRepository;

    @Transactional(readOnly = true)
    public VehiculoFichaResponse obtenerPorSlug(String slug) {
        Vehiculo v = vehiculoRepository.findBySlug(slug)
                .filter(Vehiculo::isPublicado)
                .filter(x -> x.getEstadoVenta() != EstadoVenta.VENDIDO)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el vehículo"));

        List<FotoResponse> fotos = fotoRepository.findByVehiculoIdOrderByOrdenAsc(v.getId()).stream()
                .map(this::aFoto)
                .toList();

        return new VehiculoFichaResponse(
                v.getId(),
                v.getSlug(),
                v.getModelo().getMarca().getNombre(),
                v.getModelo().getNombre(),
                v.getVersion(),
                v.getAnio(),
                v.getKilometraje(),
                v.getColor(),
                v.getMotor(),
                v.getPuertas(),
                v.getDescripcion(),
                v.getEquipamiento(),
                v.getCombustible(),
                v.getTransmision(),
                v.getCarroceria(),
                v.getCondicion(),
                v.getPrecio(),
                v.getMoneda(),
                v.getEstadoVenta(),
                fotos);
    }

    private FotoResponse aFoto(FotoVehiculo f) {
        return new FotoResponse(f.getId(), f.getUrl(), f.getOrden(), f.isPrincipal());
    }
}
