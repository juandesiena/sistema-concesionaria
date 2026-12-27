package com.desiena.concesionaria.dto;

import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.enums.Moneda;

import java.math.BigDecimal;

/** Datos de una tarjeta del catálogo público (HU-01). */
public record VehiculoListadoResponse(
        Long id,
        String slug,
        String marcaNombre,
        String modeloNombre,
        String version,
        Integer anio,
        Integer kilometraje,
        BigDecimal precio,
        Moneda moneda,
        EstadoVenta estadoVenta,
        String fotoPrincipal
) {
}
