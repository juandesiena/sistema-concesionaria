package com.desiena.concesionaria.dto;

import com.desiena.concesionaria.enums.Carroceria;
import com.desiena.concesionaria.enums.Combustible;
import com.desiena.concesionaria.enums.Condicion;
import com.desiena.concesionaria.enums.EstadoVenta;
import com.desiena.concesionaria.enums.Moneda;
import com.desiena.concesionaria.enums.Transmision;

import java.math.BigDecimal;
import java.util.List;

/** Ficha completa de un vehículo para el catálogo público (HU-03). */
public record VehiculoFichaResponse(
        Long id,
        String slug,
        String marcaNombre,
        String modeloNombre,
        String version,
        Integer anio,
        Integer kilometraje,
        String color,
        String motor,
        Integer puertas,
        String descripcion,
        String equipamiento,
        Combustible combustible,
        Transmision transmision,
        Carroceria carroceria,
        Condicion condicion,
        BigDecimal precio,
        Moneda moneda,
        EstadoVenta estadoVenta,
        List<FotoResponse> fotos
) {
}
