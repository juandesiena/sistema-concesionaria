package com.desiena.concesionaria.dto;

public record FotoResponse(
        Long id,
        String url,
        Integer orden,
        boolean principal
) {
}
