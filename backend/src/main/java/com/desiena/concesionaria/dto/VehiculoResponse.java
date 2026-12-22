package com.desiena.concesionaria.dto;

import com.desiena.concesionaria.enums.Condicion;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.enums.Moneda;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VehiculoResponse(
        Long id,
        String slug,
        Long modeloId,
        String modeloNombre,
        String marcaNombre,
        String version,
        Integer anio,
        Integer kilometraje,
        String color,
        BigDecimal precio,
        Moneda moneda,
        Condicion condicion,
        EstadoVenta estadoVenta,
        boolean publicado,
        LocalDateTime fechaCarga,
        String vendedorNombre
) {
}
