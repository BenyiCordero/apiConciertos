package org.utl.concierto.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.utl.concierto.domain.Concierto;

import java.math.BigDecimal;
import java.util.List;

/** Acceso a la colección conciertos y sus consultas básicas. */
public interface ConciertoRepository extends MongoRepository<Concierto, String> {
    List<Concierto> findByCiudadIgnoreCase(String ciudad);
    List<Concierto> findByArtistaIgnoreCase(String artista);
    List<Concierto> findByPrecioLessThanEqual(BigDecimal precio);
}
