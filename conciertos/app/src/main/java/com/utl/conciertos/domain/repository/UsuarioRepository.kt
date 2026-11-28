package com.utl.conciertos.domain.repository

import com.utl.conciertos.domain.model.Usuario

interface UsuarioRepository {
    suspend fun registrar(nombre: String, email: String, password: String): Usuario
    suspend fun iniciarSesion(email: String, password: String): Usuario
}
