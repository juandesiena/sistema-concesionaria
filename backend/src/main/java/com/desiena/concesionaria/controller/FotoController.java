package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.FotoResponse;
import com.desiena.concesionaria.service.FotoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/** Fotos de un vehículo: administrador y vendedor. */
@RestController
@RequestMapping("/api/vehiculos/{vehiculoId}/fotos")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
public class FotoController {

    private final FotoService fotoService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public FotoResponse subir(@PathVariable("vehiculoId") Long vehiculoId,
                              @RequestParam(value = "archivo", required = false) MultipartFile archivo) {
        return fotoService.subir(vehiculoId, archivo);
    }

    @GetMapping
    public List<FotoResponse> listar(@PathVariable("vehiculoId") Long vehiculoId) {
        return fotoService.listar(vehiculoId);
    }

    @PutMapping("/{fotoId}/principal")
    public List<FotoResponse> marcarPrincipal(@PathVariable("vehiculoId") Long vehiculoId,
                                              @PathVariable("fotoId") Long fotoId) {
        return fotoService.marcarPrincipal(vehiculoId, fotoId);
    }

    /** Body: lista de ids en el orden deseado, por ejemplo [3, 1, 2]. */
    @PutMapping("/orden")
    public List<FotoResponse> reordenar(@PathVariable("vehiculoId") Long vehiculoId,
                                        @RequestBody List<Long> idsEnOrden) {
        return fotoService.reordenar(vehiculoId, idsEnOrden);
    }

    @DeleteMapping("/{fotoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable("vehiculoId") Long vehiculoId,
                         @PathVariable("fotoId") Long fotoId) {
        fotoService.eliminar(vehiculoId, fotoId);
    }
}
