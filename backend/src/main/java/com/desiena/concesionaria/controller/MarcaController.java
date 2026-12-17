package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.MarcaRequest;
import com.desiena.concesionaria.dto.MarcaResponse;
import com.desiena.concesionaria.dto.ModeloRequest;
import com.desiena.concesionaria.dto.ModeloResponse;
import com.desiena.concesionaria.service.MarcaService;
import com.desiena.concesionaria.service.ModeloService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Ver marcas y modelos: cualquier usuario con sesión (los vendedores los necesitan para cargar autos).
 * Crear, editar y eliminar: solo el administrador.
 */
@RestController
@RequestMapping("/api/marcas")
@RequiredArgsConstructor
public class MarcaController {

    private final MarcaService marcaService;
    private final ModeloService modeloService;

    @GetMapping
    public List<MarcaResponse> listar() {
        return marcaService.listar();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public MarcaResponse crear(@Valid @RequestBody MarcaRequest request) {
        return marcaService.crear(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public MarcaResponse actualizar(@PathVariable("id") Long id, @Valid @RequestBody MarcaRequest request) {
        return marcaService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable("id") Long id) {
        marcaService.eliminar(id);
    }

    @GetMapping("/{marcaId}/modelos")
    public List<ModeloResponse> listarModelos(@PathVariable("marcaId") Long marcaId) {
        return modeloService.listarPorMarca(marcaId);
    }

    @PostMapping("/{marcaId}/modelos")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public ModeloResponse crearModelo(@PathVariable("marcaId") Long marcaId,
                                      @Valid @RequestBody ModeloRequest request) {
        return modeloService.crear(marcaId, request);
    }
}
