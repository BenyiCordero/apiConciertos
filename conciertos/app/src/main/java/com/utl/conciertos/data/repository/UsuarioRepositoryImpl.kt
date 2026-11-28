package com.utl.conciertos.data.repository

import com.utl.conciertos.data.remote.ApiService
import com.utl.conciertos.data.remote.dto.LoginRequestDto
import com.utl.conciertos.data.remote.dto.UsuarioRequestDto
import com.utl.conciertos.domain.model.Usuario
import com.utl.conciertos.domain.repository.UsuarioRepository

class UsuarioRepositoryImpl(private val api: ApiService) : UsuarioRepository {
    override suspend fun registrar(nombre: String, email: String, password: String): Usuario =
        api.registrarUsuario(UsuarioRequestDto(nombre, email, password)).toDomain()

    override suspend fun iniciarSesion(email: String, password: String): Usuario =
        api.iniciarSesion(LoginRequestDto(email, password)).toDomain()
}
