package org.utl.concierto.service.impl;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.utl.concierto.domain.Concierto;
import org.utl.concierto.dto.ConciertoRequest;
import org.utl.concierto.dto.ConciertoResponse;
import org.utl.concierto.exception.NotFoundException;
import org.utl.concierto.repository.ConciertoRepository;
import org.utl.concierto.service.ConciertoService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Implementa las operaciones de negocio de la API de conciertos. */
@Service
public class ConciertoServiceImpl implements ConciertoService {

    private final ConciertoRepository repository;
    private final MongoTemplate mongoTemplate;

    public ConciertoServiceImpl(ConciertoRepository repository, MongoTemplate mongoTemplate) {
        this.repository = repository;
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public List<ConciertoResponse> listar(String ciudad, String artista, BigDecimal precioMaximo) {
        // Construye una consulta con los filtros recibidos por la URL.
        List<Criteria> filtros = new ArrayList<>();
        if (ciudad != null && !ciudad.isBlank()) {
            filtros.add(Criteria.where("ciudad").regex("^" + regexSeguro(ciudad) + "$", "i"));
        }
        if (artista != null && !artista.isBlank()) {
            filtros.add(Criteria.where("artista").regex("^" + regexSeguro(artista) + "$", "i"));
        }
        if (precioMaximo != null) {
            filtros.add(Criteria.where("precio").lte(precioMaximo));
        }

        Query query = new Query();
        if (!filtros.isEmpty()) {
            query.addCriteria(new Criteria().andOperator(filtros));
        }

        return mongoTemplate.find(query, Concierto.class).stream()
                .map(ConciertoResponse::from)
                .toList();
    }

    @Override
    public ConciertoResponse obtenerPorId(String id) {
        return ConciertoResponse.from(buscar(id));
    }

    @Override
    @Transactional
    public ConciertoResponse crear(ConciertoRequest request) {
        // Convierte los datos validados y los guarda en MongoDB.
        Concierto concierto = desdeRequest(request);
        return ConciertoResponse.from(repository.save(concierto));
    }

    @Override
    @Transactional
    public ConciertoResponse actualizar(String id, ConciertoRequest request) {
        // Busca el registro existente y reemplaza sus datos editables.
        Concierto concierto = buscar(id);
        concierto.setNombre(request.nombre());
        concierto.setArtista(request.artista());
        concierto.setFecha(request.fecha());
        concierto.setLugar(request.lugar());
        concierto.setCiudad(request.ciudad());
        concierto.setPrecio(request.precio());
        concierto.setBoletosDisponibles(request.boletosDisponibles());
        return ConciertoResponse.from(repository.save(concierto));
    }

    @Override
    @Transactional
    public void eliminar(String id) {
        // Elimina únicamente un concierto que exista.
        repository.delete(buscar(id));
    }

    private Concierto buscar(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Concierto no encontrado con id: " + id));
    }

    private Concierto desdeRequest(ConciertoRequest request) {
        return new Concierto(request.nombre(), request.artista(), request.fecha(), request.lugar(),
                request.ciudad(), request.precio(), request.boletosDisponibles());
    }

    private String regexSeguro(String valor) {
        return java.util.regex.Pattern.quote(valor.trim());
    }
}
