package org.utl.concierto.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Datos recibidos para crear o actualizar un concierto. */
public record ConciertoRequest(
        @NotBlank(message = "El nombre es obligatorio") String nombre,
        @NotBlank(message = "El artista es obligatorio") String artista,
        @NotNull(message = "La fecha es obligatoria") LocalDate fecha,
        @NotBlank(message = "El lugar es obligatorio") String lugar,
        @NotBlank(message = "La ciudad es obligatoria") String ciudad,
        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", message = "El precio no puede ser negativo") BigDecimal precio,
        @NotNull(message = "La cantidad de boletos es obligatoria")
        @Min(value = 0, message = "Los boletos disponibles no pueden ser negativos") Integer boletosDisponibles
) {
}
