package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.CambioEstadoRequest;
import com.desiena.concesionaria.dto.VehiculoResponse;
import com.desiena.concesionaria.service.EstadoVentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Cambiar el estado de venta: administrador y vendedor. */
@RestController
@RequestMapping("/api/vehiculos/{id}/estado")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
public class EstadoVentaController {

    private final EstadoVentaService estadoVentaService;

    @PutMapping
    public VehiculoResponse cambiar(@PathVariable("id") Long id,
                                    @Valid @RequestBody CambioEstadoRequest request) {
        return estadoVentaService.cambiarEstado(id, request);
    }
}
