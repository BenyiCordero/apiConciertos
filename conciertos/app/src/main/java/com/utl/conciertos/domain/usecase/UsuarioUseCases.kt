package com.utl.conciertos.domain.usecase

import com.utl.conciertos.domain.model.Usuario
import com.utl.conciertos.domain.repository.UsuarioRepository

class IniciarSesionUseCase(private val repository: UsuarioRepository) {
    suspend operator fun invoke(email: String, password: String): Usuario =
        repository.iniciarSesion(email, password)
}

class RegistrarUsuarioUseCase(private val repository: UsuarioRepository) {
    suspend operator fun invoke(nombre: String, email: String, password: String): Usuario =
        repository.registrar(nombre, email, password)
}
