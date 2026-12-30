package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.VehiculoFichaResponse;
import com.desiena.concesionaria.service.FichaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Ficha pública: no requiere token. */
@RestController
@RequestMapping("/api/publico/vehiculos/{slug}")
@RequiredArgsConstructor
public class FichaController {

    private final FichaService fichaService;

    @GetMapping
    public VehiculoFichaResponse obtener(@PathVariable("slug") String slug) {
        return fichaService.obtenerPorSlug(slug);
    }
}
