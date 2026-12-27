package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.VehiculoListadoResponse;
import com.desiena.concesionaria.service.CatalogoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Catálogo público: no requiere token (la ruta /api/publico/** es pública en SecurityConfig). */
@RestController
@RequestMapping("/api/publico/vehiculos")
@RequiredArgsConstructor
public class CatalogoController {

    private final CatalogoService catalogoService;

    @GetMapping
    public List<VehiculoListadoResponse> listar() {
        return catalogoService.listarPublicados();
    }
}
