package com.desiena.concesionaria.dto;

public record ModeloResponse(
        Long id,
        String nombre,
        Long marcaId,
        String marcaNombre
) {
}
