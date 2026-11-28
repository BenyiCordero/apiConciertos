package com.utl.conciertos.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.utl.conciertos.AppContainer
import com.utl.conciertos.domain.usecase.IniciarSesionUseCase
import com.utl.conciertos.domain.usecase.RegistrarUsuarioUseCase
import com.utl.conciertos.presentation.common.UiState
import com.utl.conciertos.presentation.common.executeRequest
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val login = IniciarSesionUseCase(AppContainer.usuarioRepository)
    private val register = RegistrarUsuarioUseCase(AppContainer.usuarioRepository)

    var state by mutableStateOf<UiState<com.utl.conciertos.domain.model.Usuario>>(UiState.Idle)
        private set

    fun iniciarSesion(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            state = UiState.Error("Completa el correo y la contraseña")
            return
        }
        viewModelScope.launch {
            state = UiState.Loading
            state = executeRequest { login(email.trim(), password) }
        }
    }

    fun registrar(nombre: String, email: String, password: String, confirmacion: String) {
        when {
            nombre.isBlank() || email.isBlank() || password.isBlank() -> {
                state = UiState.Error("Completa todos los campos")
                return
            }
            password.length < 6 -> {
                state = UiState.Error("La contraseña debe tener al menos 6 caracteres")
                return
            }
            password != confirmacion -> {
                state = UiState.Error("Las contraseñas no coinciden")
                return
            }
        }
        viewModelScope.launch {
            state = UiState.Loading
            state = executeRequest { register(nombre.trim(), email.trim(), password) }
        }
    }

    fun clearState() {
        state = UiState.Idle
    }
}
