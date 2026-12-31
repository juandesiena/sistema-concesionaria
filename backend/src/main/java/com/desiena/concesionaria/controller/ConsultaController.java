package com.desiena.concesionaria.controller;

import com.desiena.concesionaria.dto.ConsultaRequest;
import com.desiena.concesionaria.dto.ConsultaResponse;
import com.desiena.concesionaria.service.ConsultaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Consultas públicas: no requiere token (hay que permitir el POST en SecurityConfig). */
@RestController
@RequestMapping("/api/publico/consultas")
@RequiredArgsConstructor
public class ConsultaController {

    private final ConsultaService consultaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConsultaResponse enviar(@Valid @RequestBody ConsultaRequest request) {
        return consultaService.enviar(request);
    }
}
