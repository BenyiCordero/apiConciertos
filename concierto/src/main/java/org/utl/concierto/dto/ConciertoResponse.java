package org.utl.concierto.dto;

import org.utl.concierto.domain.Concierto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Representación que la API devuelve al cliente. */
public record ConciertoResponse(
        String id,
        String nombre,
        String artista,
        LocalDate fecha,
        String lugar,
        String ciudad,
        BigDecimal precio,
        Integer boletosDisponibles
) {
    /** Convierte la entidad de MongoDB en una respuesta REST. */
    public static ConciertoResponse from(Concierto concierto) {
        return new ConciertoResponse(
                concierto.getId(), concierto.getNombre(), concierto.getArtista(),
                concierto.getFecha(), concierto.getLugar(), concierto.getCiudad(),
                concierto.getPrecio(), concierto.getBoletosDisponibles());
    }
}
