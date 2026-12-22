package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.VehiculoRequest;
import com.desiena.concesionaria.dto.VehiculoResponse;
import com.desiena.concesionaria.entity.Modelo;
import com.desiena.concesionaria.entity.Usuario;
import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.enums.Condicion;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.exception.RecursoNoEncontradoException;
import com.desiena.concesionaria.repository.ModeloRepository;
import com.desiena.concesionaria.repository.UsuarioRepository;
import com.desiena.concesionaria.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final ModeloRepository modeloRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional(readOnly = true)
    public VehiculoResponse obtener(Long id) {
        return aRespuesta(buscar(id));
    }

    /**
     * Crea un vehículo oculto y disponible (HU-16: se publica después, con al menos una foto).
     * emailVendedor viene del token: queda registrado quién lo cargó.
     */
    @Transactional
    public VehiculoResponse crear(VehiculoRequest request, String emailVendedor) {
        Modelo modelo = buscarModelo(request.modeloId());
        Usuario vendedor = usuarioRepository.findByEmail(emailVendedor)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el usuario que carga el vehículo"));

        Vehiculo vehiculo = new Vehiculo();
        aplicarDatos(vehiculo, request, modelo);
        vehiculo.setEstadoVenta(EstadoVenta.DISPONIBLE);
        vehiculo.setPublicado(false);
        vehiculo.setVendedor(vendedor);

        // El slug necesita el id, que MySQL asigna al guardar: primero se guarda y después se completa.
        vehiculo = vehiculoRepository.save(vehiculo);
        vehiculo.setSlug(generarSlug(vehiculo));
        vehiculo = vehiculoRepository.save(vehiculo);

        return aRespuesta(vehiculo);
    }

    /**
     * Edita los datos del vehículo (HU-13). El slug NO cambia: los links ya compartidos siguen funcionando.
     * Tampoco se tocan el estado de venta, la publicación, el vendedor ni la fecha de carga.
     */
    @Transactional
    public VehiculoResponse actualizar(Long id, VehiculoRequest request) {
        Vehiculo vehiculo = buscar(id);
        Modelo modelo = buscarModelo(request.modeloId());

        aplicarDatos(vehiculo, request, modelo);
        return aRespuesta(vehiculoRepository.save(vehiculo));
    }

    private void aplicarDatos(Vehiculo vehiculo, VehiculoRequest request, Modelo modelo) {
        vehiculo.setModelo(modelo);
        vehiculo.setVersion(limpiar(request.version()));
        vehiculo.setAnio(request.anio());
        vehiculo.setKilometraje(request.kilometraje() != null ? request.kilometraje() : 0);
        vehiculo.setColor(limpiar(request.color()));
        vehiculo.setMotor(limpiar(request.motor()));
        vehiculo.setPuertas(request.puertas());
        vehiculo.setDescripcion(limpiar(request.descripcion()));
        vehiculo.setEquipamiento(limpiar(request.equipamiento()));
        if (request.condicion() != null) {
            vehiculo.setCondicion(request.condicion());
        }
        vehiculo.setCombustible(request.combustible());
        vehiculo.setTransmision(request.transmision());
        vehiculo.setCarroceria(request.carroceria());
        vehiculo.setPrecio(request.precio());
        vehiculo.setMoneda(request.moneda());
    }

    private Vehiculo buscar(Long id) {
        return vehiculoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el vehículo con id " + id));
    }

    private Modelo buscarModelo(Long modeloId) {
        return modeloRepository.findById(modeloId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el modelo con id " + modeloId));
    }

    private String generarSlug(Vehiculo vehiculo) {
        return SlugGenerator.generar(
                vehiculo.getModelo().getMarca().getNombre(),
                vehiculo.getModelo().getNombre(),
                String.valueOf(vehiculo.getAnio()),
                String.valueOf(vehiculo.getId()));
    }

    private String limpiar(String texto) {
        if (texto == null) {
            return null;
        }
        String t = texto.trim();
        return t.isEmpty() ? null : t;
    }

    private VehiculoResponse aRespuesta(Vehiculo v) {
        return new VehiculoResponse(
                v.getId(),
                v.getSlug(),
                v.getModelo().getId(),
                v.getModelo().getNombre(),
                v.getModelo().getMarca().getNombre(),
                v.getVersion(),
                v.getAnio(),
                v.getKilometraje(),
                v.getColor(),
                v.getPrecio(),
                v.getMoneda(),
                v.getCondicion() != null ? v.getCondicion() : Condicion.USADO,
                v.getEstadoVenta(),
                v.isPublicado(),
                v.getFechaCarga(),
                v.getVendedor() != null ? v.getVendedor().getNombre() : null);
    }
}