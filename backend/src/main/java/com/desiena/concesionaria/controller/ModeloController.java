package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.ModeloRequest;
import com.desiena.concesionaria.dto.ModeloResponse;
import com.desiena.concesionaria.service.ModeloService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Editar y eliminar modelos: solo el administrador. */
@RestController
@RequestMapping("/api/modelos")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class ModeloController {

    private final ModeloService modeloService;

    @PutMapping("/{id}")
    public ModeloResponse actualizar(@PathVariable("id") Long id, @Valid @RequestBody ModeloRequest request) {
        return modeloService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable("id") Long id) {
        modeloService.eliminar(id);
    }
}
