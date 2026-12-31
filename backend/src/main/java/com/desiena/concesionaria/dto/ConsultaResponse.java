package com.desiena.concesionaria.dto;

import java.time.LocalDateTime;

public record ConsultaResponse(
        Long id,
        String mensaje,
        LocalDateTime fecha
) {
}
