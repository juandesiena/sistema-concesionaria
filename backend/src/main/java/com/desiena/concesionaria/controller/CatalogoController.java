package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.FiltrosCatalogo;
import com.desiena.concesionaria.dto.VehiculoListadoResponse;
import com.desiena.concesionaria.service.CatalogoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Catálogo público con filtros opcionales por query string. Sin login. */
@RestController
@RequestMapping("/api/publico/vehiculos")
@RequiredArgsConstructor
public class CatalogoController {

    private final CatalogoService catalogoService;

    @GetMapping
    public List<VehiculoListadoResponse> listar(FiltrosCatalogo filtros) {
        return catalogoService.listar(filtros);
    }
}
