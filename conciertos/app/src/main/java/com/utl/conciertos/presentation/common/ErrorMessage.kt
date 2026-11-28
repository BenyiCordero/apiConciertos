package com.utl.conciertos.presentation.common

import retrofit2.HttpException
import java.io.IOException

suspend fun <T> executeRequest(block: suspend () -> T): UiState<T> = try {
    UiState.Success(block())
} catch (exception: HttpException) {
    val message = when (exception.code()) {
        401 -> "Correo o contraseña incorrectos"
        409 -> "El correo ya está registrado"
        400 -> "Revisa los datos introducidos"
        else -> "El servidor respondió con un error (${exception.code()})"
    }
    UiState.Error(message)
} catch (_: IOException) {
    UiState.Error("No se pudo conectar con la API. Verifica que esté ejecutándose.")
} catch (exception: Exception) {
    UiState.Error(exception.message ?: "Ocurrió un error inesperado")
}
