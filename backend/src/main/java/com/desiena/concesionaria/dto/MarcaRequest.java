package com.desiena.concesionaria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MarcaRequest(
        @NotBlank(message = "El nombre de la marca es obligatorio")
        @Size(max = 60, message = "El nombre de la marca no puede superar los 60 caracteres")
        String nombre
) {
}
