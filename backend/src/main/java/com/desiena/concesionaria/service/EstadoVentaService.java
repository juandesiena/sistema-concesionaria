package com.desiena.concesionaria.service;

import com.desiena.concesionaria.dto.CambioEstadoRequest;
import com.desiena.concesionaria.dto.VehiculoResponse;
import com.desiena.concesionaria.entity.Vehiculo;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.exception.RecursoNoEncontradoException;
import com.desiena.concesionaria.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/** Cambio de estado de venta (HU-15): disponible, reservado o vendido. */
@Service
@RequiredArgsConstructor
public class EstadoVentaService {

    private final VehiculoRepository vehiculoRepository;
    private final VehiculoService vehiculoService;

    @Transactional
    public VehiculoResponse cambiarEstado(Long id, CambioEstadoRequest request) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el vehículo con id " + id));

        if (request.estadoVenta() == EstadoVenta.VENDIDO) {
            if (request.fechaVenta() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Para marcar el vehículo como vendido necesita la fecha de venta");
            }
            if (request.precioFinal() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Para marcar el vehículo como vendido necesita el precio final");
            }
            vehiculo.setFechaVenta(request.fechaVenta());
            vehiculo.setPrecioFinal(request.precioFinal());
        } else {
            // Si deja de estar vendido, se borran los datos de la venta anterior.
            vehiculo.setFechaVenta(null);
            vehiculo.setPrecioFinal(null);
        }

        vehiculo.setEstadoVenta(request.estadoVenta());
        if (request.estadoVenta() == EstadoVenta.VENDIDO) {
            vehiculo.setPublicado(false);
        }
        vehiculoRepository.save(vehiculo);
        return vehiculoService.obtener(id);
    }
}
