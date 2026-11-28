package com.utl.conciertos.data.remote.dto

data class ConciertoDto(
    val id: String,
    val nombre: String,
    val artista: String,
    val fecha: String,
    val lugar: String,
    val ciudad: String,
    val precio: Double,
    val boletosDisponibles: Int
)

data class ConciertoRequestDto(
    val nombre: String,
    val artista: String,
    val fecha: String,
    val lugar: String,
    val ciudad: String,
    val precio: Double,
    val boletosDisponibles: Int
)
