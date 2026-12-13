package com.desiena.concesionaria.dto;

import java.util.Map;

public record ErrorResponse(
        int estado,
        String mensaje,
        Map<String, String> detalles
) {
}
