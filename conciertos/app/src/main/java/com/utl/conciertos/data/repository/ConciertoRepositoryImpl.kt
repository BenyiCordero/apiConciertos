package com.utl.conciertos.data.repository

import com.utl.conciertos.data.remote.ApiService
import com.utl.conciertos.data.remote.dto.ConciertoRequestDto
import com.utl.conciertos.domain.model.Concierto
import com.utl.conciertos.domain.model.ConciertoInput
import com.utl.conciertos.domain.repository.ConciertoRepository

class ConciertoRepositoryImpl(private val api: ApiService) : ConciertoRepository {
    override suspend fun listar(ciudad: String?, artista: String?, precioMaximo: Double?): List<Concierto> =
        api.listarConciertos(ciudad, artista, precioMaximo).map { it.toDomain() }

    override suspend fun obtener(id: String): Concierto = api.obtenerConcierto(id).toDomain()

    override suspend fun guardar(input: ConciertoInput, id: String?): Concierto {
        val request = ConciertoRequestDto(
            input.nombre, input.artista, input.fecha, input.lugar,
            input.ciudad, input.precio, input.boletosDisponibles
        )
        return if (id == null) api.crearConcierto(request).toDomain()
        else api.actualizarConcierto(id, request).toDomain()
    }

    override suspend fun eliminar(id: String) {
        api.eliminarConcierto(id)
    }
}
