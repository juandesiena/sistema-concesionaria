package com.desiena.concesionaria.dto;

import com.desiena.concesionaria.enums.Carroceria;
import com.desiena.concesionaria.enums.Combustible;
import com.desiena.concesionaria.enums.Condicion;
import com.desiena.concesionaria.enums.Moneda;
import com.desiena.concesionaria.enums.Transmision;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record VehiculoRequest(
        @NotNull(message = "El modelo es obligatorio")
        Long modeloId,

        @Size(max = 100, message = "La versión no puede superar los 100 caracteres")
        String version,

        @NotNull(message = "El año es obligatorio")
        @Min(value = 1900, message = "El año debe ser 1900 o posterior")
        @Max(value = 2100, message = "El año no es válido")
        Integer anio,

        @PositiveOrZero(message = "El kilometraje no puede ser negativo")
        Integer kilometraje,

        @Size(max = 40, message = "El color no puede superar los 40 caracteres")
        String color,

        @Size(max = 60, message = "El motor no puede superar los 60 caracteres")
        String motor,

        @Min(value = 2, message = "Las puertas deben ser al menos 2")
        @Max(value = 6, message = "Las puertas no pueden ser más de 6")
        Integer puertas,

        @Size(max = 3000, message = "La descripción es demasiado larga")
        String descripcion,

        @Size(max = 2000, message = "El equipamiento es demasiado largo")
        String equipamiento,

        Condicion condicion,
        Combustible combustible,
        Transmision transmision,
        Carroceria carroceria,

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio debe ser mayor a cero")
        BigDecimal precio,

        @NotNull(message = "La moneda es obligatoria (USD o ARS)")
        Moneda moneda
) {
}
