package com.utl.conciertos.data.remote.dto

data class UsuarioRequestDto(
    val nombre: String,
    val email: String,
    val password: String
)

data class LoginRequestDto(
    val email: String,
    val password: String
)

data class UsuarioResponseDto(
    val id: String,
    val nombre: String,
    val email: String
)
