package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.VehiculoResponse;
import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.exception.ConflictoException;
import com.desiena.concesionaria.exception.RecursoNoEncontradoException;
import com.desiena.concesionaria.repository.FotoVehiculoRepository;
import com.desiena.concesionaria.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Publicar u ocultar vehículos (HU-16). */
@Service
@RequiredArgsConstructor
public class PublicacionService {

    private final VehiculoRepository vehiculoRepository;
    private final FotoVehiculoRepository fotoRepository;
    private final VehiculoService vehiculoService;

    /**
     * Publicar: requiere al menos una foto y que el vehículo no esté vendido.
     * Ocultar: siempre permitido.
     */
    @Transactional
    public VehiculoResponse cambiarPublicacion(Long id, boolean publicar) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el vehículo con id " + id));

        if (publicar) {
            if (vehiculo.getEstadoVenta() == EstadoVenta.VENDIDO) {
                throw new ConflictoException("No se puede publicar un vehículo vendido");
            }
            if (fotoRepository.countByVehiculoId(id) == 0) {
                throw new ConflictoException("Para publicar el vehículo necesita al menos una foto");
            }
        }

        vehiculo.setPublicado(publicar);
        vehiculoRepository.save(vehiculo);
        return vehiculoService.obtener(id);
    }
}
