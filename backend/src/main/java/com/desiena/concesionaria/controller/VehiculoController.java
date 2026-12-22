package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.VehiculoRequest;
import com.desiena.concesionaria.dto.VehiculoResponse;
import com.desiena.concesionaria.service.VehiculoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Cargar, ver y editar vehículos: administrador y vendedor. */
@RestController
@RequestMapping("/api/vehiculos")
@RequiredArgsConstructor
public class VehiculoController {

    private final VehiculoService vehiculoService;

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    public VehiculoResponse obtener(@PathVariable("id") Long id) {
        return vehiculoService.obtener(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculoResponse crear(@Valid @RequestBody VehiculoRequest request,
                                  @AuthenticationPrincipal Jwt jwt) {
        return vehiculoService.crear(request, jwt.getSubject());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    public VehiculoResponse actualizar(@PathVariable("id") Long id,
                                       @Valid @RequestBody VehiculoRequest request) {
        return vehiculoService.actualizar(id, request);
    }
}