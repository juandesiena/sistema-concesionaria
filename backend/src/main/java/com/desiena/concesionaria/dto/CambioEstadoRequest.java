package com.desiena.concesionaria.dto;

import com.desiena.concesionaria.enums.EstadoVenta;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

/** fechaVenta y precioFinal son obligatorios solo cuando el estado es VENDIDO. */
public record CambioEstadoRequest(
        @NotNull(message = "El estado es obligatorio (DISPONIBLE, RESERVADO o VENDIDO)")
        EstadoVenta estadoVenta,

        LocalDate fechaVenta,

        @DecimalMin(value = "0.01", message = "El precio final debe ser mayor a cero")
        BigDecimal precioFinal
) {
}
