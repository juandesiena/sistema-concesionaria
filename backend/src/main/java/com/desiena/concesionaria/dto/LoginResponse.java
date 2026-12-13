package com.desiena.concesionaria.dto;

import com.desiena.concesionaria.enums.Rol;

public record LoginResponse(
        String token,
        String tipo,
        long expiraEnSegundos,
        Long id,
        String nombre,
        String email,
        Rol rol
) {
}
