package org.utl.concierto.service;

import org.utl.concierto.dto.ConciertoRequest;
import org.utl.concierto.dto.ConciertoResponse;

import java.math.BigDecimal;
import java.util.List;

/** Reglas de negocio para administrar conciertos. */
public interface ConciertoService {
    List<ConciertoResponse> listar(String ciudad, String artista, BigDecimal precioMaximo);
    ConciertoResponse obtenerPorId(String id);
    ConciertoResponse crear(ConciertoRequest request);
    ConciertoResponse actualizar(String id, ConciertoRequest request);
    void eliminar(String id);
}
