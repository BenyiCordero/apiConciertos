package org.utl.concierto.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.utl.concierto.dto.ConciertoRequest;
import org.utl.concierto.dto.ConciertoResponse;
import org.utl.concierto.service.ConciertoService;

import java.math.BigDecimal;
import java.util.List;

/** Expone los endpoints REST para administrar conciertos. */
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/conciertos")
public class ConciertoController {

    private final ConciertoService service;

    public ConciertoController(ConciertoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ConciertoResponse>> listar(
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String artista,
            @RequestParam(required = false) BigDecimal precioMaximo) {
        // Los parámetros son opcionales y permiten realizar consultas filtradas.
        return ResponseEntity.ok(service.listar(ciudad, artista, precioMaximo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConciertoResponse> obtenerPorId(@PathVariable String id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<ConciertoResponse> crear(@Valid @RequestBody ConciertoRequest request) {
        // @Valid ejecuta las validaciones del DTO antes de llegar al servicio.
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConciertoResponse> actualizar(
            @PathVariable String id, @Valid @RequestBody ConciertoRequest request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
