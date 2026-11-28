package org.utl.concierto.domain;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Documento que representa un concierto almacenado en MongoDB. */
@Document(collection = "conciertos")
public class Concierto {

    @Id
    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El artista es obligatorio")
    private String artista;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotBlank(message = "El lugar es obligatorio")
    private String lugar;

    @NotBlank(message = "La ciudad es obligatoria")
    private String ciudad;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El precio no puede ser negativo")
    private BigDecimal precio;

    @NotNull(message = "La cantidad de boletos es obligatoria")
    @Min(value = 0, message = "Los boletos disponibles no pueden ser negativos")
    private Integer boletosDisponibles;

    public Concierto() {
    }

    public Concierto(String nombre, String artista, LocalDate fecha, String lugar,
                     String ciudad, BigDecimal precio, Integer boletosDisponibles) {
        this.nombre = nombre;
        this.artista = artista;
        this.fecha = fecha;
        this.lugar = lugar;
        this.ciudad = ciudad;
        this.precio = precio;
        this.boletosDisponibles = boletosDisponibles;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public Integer getBoletosDisponibles() { return boletosDisponibles; }
    public void setBoletosDisponibles(Integer boletosDisponibles) { this.boletosDisponibles = boletosDisponibles; }
}
