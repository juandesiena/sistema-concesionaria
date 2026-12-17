package com.desiena.concesionaria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ModeloRequest(
        @NotBlank(message = "El nombre del modelo es obligatorio")
        @Size(max = 80, message = "El nombre del modelo no puede superar los 80 caracteres")
        String nombre
) {
}
