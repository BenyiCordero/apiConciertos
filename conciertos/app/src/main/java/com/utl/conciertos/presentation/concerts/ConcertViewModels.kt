package com.utl.conciertos.presentation.concerts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.utl.conciertos.AppContainer
import com.utl.conciertos.domain.model.Concierto
import com.utl.conciertos.domain.model.ConciertoInput
import com.utl.conciertos.domain.usecase.GuardarConciertoUseCase
import com.utl.conciertos.domain.usecase.EliminarConciertoUseCase
import com.utl.conciertos.domain.usecase.ListarConciertosUseCase
import com.utl.conciertos.domain.usecase.ObtenerConciertoUseCase
import com.utl.conciertos.presentation.common.UiState
import com.utl.conciertos.presentation.common.executeRequest
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

class ConcertListViewModel : ViewModel() {
    private val list = ListarConciertosUseCase(AppContainer.conciertoRepository)
    var state by mutableStateOf<UiState<List<Concierto>>>(UiState.Idle)
        private set

    fun cargar(ciudad: String? = null, artista: String? = null, precio: Double? = null) {
        viewModelScope.launch {
            state = UiState.Loading
            state = executeRequest { list(ciudad, artista, precio) }
        }
    }
}

class ConcertDetailViewModel : ViewModel() {
    private val get = ObtenerConciertoUseCase(AppContainer.conciertoRepository)
    private val delete = EliminarConciertoUseCase(AppContainer.conciertoRepository)
    var state by mutableStateOf<UiState<Concierto>>(UiState.Idle)
        private set
    var deleteState by mutableStateOf<UiState<Unit>>(UiState.Idle)
        private set

    fun cargar(id: String, recargar: Boolean = false) {
        if (!recargar && state !is UiState.Idle) return
        viewModelScope.launch {
            state = UiState.Loading
            state = executeRequest { get(id) }
        }
    }

    fun eliminar(id: String) {
        viewModelScope.launch {
            deleteState = UiState.Loading
            deleteState = executeRequest { delete(id) }
        }
    }
}

class ConcertFormViewModel : ViewModel() {
    private val save = GuardarConciertoUseCase(AppContainer.conciertoRepository)
    var state by mutableStateOf<UiState<Concierto>>(UiState.Idle)
        private set

    fun guardar(input: ConciertoInput, id: String?) {
        val error = when {
            input.nombre.isBlank() || input.artista.isBlank() || input.fecha.isBlank() ||
                input.lugar.isBlank() || input.ciudad.isBlank() -> "Completa todos los campos"
            !fechaValida(input.fecha) -> "La fecha debe tener el formato AAAA-MM-DD"
            input.precio < 0 -> "El precio no puede ser negativo"
            input.boletosDisponibles < 0 -> "Los boletos no pueden ser negativos"
            else -> null
        }
        if (error != null) {
            state = UiState.Error(error)
            return
        }
        viewModelScope.launch {
            state = UiState.Loading
            state = executeRequest { save(input, id) }
        }
    }

    private fun fechaValida(value: String): Boolean = try {
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { isLenient = false }
        val parsedDate = formatter.parse(value)
        parsedDate != null && formatter.format(parsedDate) == value
    } catch (_: Exception) {
        false
    }
}
