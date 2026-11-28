package com.utl.conciertos.data.repository

import com.utl.conciertos.data.remote.dto.ConciertoDto
import com.utl.conciertos.data.remote.dto.UsuarioResponseDto
import com.utl.conciertos.domain.model.Concierto
import com.utl.conciertos.domain.model.Usuario

fun ConciertoDto.toDomain() = Concierto(id, nombre, artista, fecha, lugar, ciudad, precio, boletosDisponibles)
fun UsuarioResponseDto.toDomain() = Usuario(id, nombre, email)
