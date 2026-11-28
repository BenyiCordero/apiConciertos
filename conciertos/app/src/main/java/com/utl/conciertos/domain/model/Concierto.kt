package com.utl.conciertos.domain.model

data class Concierto(
    val id: String,
    val nombre: String,
    val artista: String,
    val fecha: String,
    val lugar: String,
    val ciudad: String,
    val precio: Double,
    val boletosDisponibles: Int
)

data class Usuario(
    val id: String,
    val nombre: String,
    val email: String
)

data class ConciertoInput(
    val nombre: String,
    val artista: String,
    val fecha: String,
    val lugar: String,
    val ciudad: String,
    val precio: Double,
    val boletosDisponibles: Int
)
