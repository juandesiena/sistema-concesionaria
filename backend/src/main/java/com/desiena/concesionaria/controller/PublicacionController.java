package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.PublicacionRequest;
import com.desiena.concesionaria.dto.VehiculoResponse;
import com.desiena.concesionaria.service.PublicacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Publicar u ocultar vehículos: administrador y vendedor. */
@RestController
@RequestMapping("/api/vehiculos/{id}/publicacion")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
public class PublicacionController {

    private final PublicacionService publicacionService;

    @PutMapping
    public VehiculoResponse cambiar(@PathVariable("id") Long id,
                                    @Valid @RequestBody PublicacionRequest request) {
        return publicacionService.cambiarPublicacion(id, request.publicado());
    }
}
