package com.desiena.concesionaria.dto;

import jakarta.validation.constraints.NotNull;

public record PublicacionRequest(
        @NotNull(message = "Indicá si el vehículo se publica (true) o se oculta (false)")
        Boolean publicado
) {
}
