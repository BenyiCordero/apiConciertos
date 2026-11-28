package com.utl.conciertos.domain.usecase

import com.utl.conciertos.domain.model.Concierto
import com.utl.conciertos.domain.model.ConciertoInput
import com.utl.conciertos.domain.repository.ConciertoRepository

class ListarConciertosUseCase(private val repository: ConciertoRepository) {
    suspend operator fun invoke(ciudad: String?, artista: String?, precioMaximo: Double?): List<Concierto> =
        repository.listar(ciudad, artista, precioMaximo)
}

class ObtenerConciertoUseCase(private val repository: ConciertoRepository) {
    suspend operator fun invoke(id: String): Concierto = repository.obtener(id)
}

class GuardarConciertoUseCase(private val repository: ConciertoRepository) {
    suspend operator fun invoke(input: ConciertoInput, id: String? = null): Concierto =
        repository.guardar(input, id)
}

class EliminarConciertoUseCase(private val repository: ConciertoRepository) {
    suspend operator fun invoke(id: String) = repository.eliminar(id)
}
