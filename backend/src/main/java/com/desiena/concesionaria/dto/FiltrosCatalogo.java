package com.desiena.concesionaria.dto;

import com.desiena.concesionaria.enums.Moneda;

import java.math.BigDecimal;

/**
 * Filtros del catálogo (HU-02). Todos opcionales.
 * El precio se compara en la moneda indicada: si no se pone "moneda", no se filtra por precio
 * (USD y ARS no se pueden comparar directamente).
 */
public record FiltrosCatalogo(
        String marca,
        String modelo,
        Moneda moneda,
        BigDecimal precioMin,
        BigDecimal precioMax,
        Integer anioMin,
        Integer anioMax,
        Integer kmMax
) {
}
