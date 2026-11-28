package com.utl.conciertos.domain.repository

import com.utl.conciertos.domain.model.Concierto
import com.utl.conciertos.domain.model.ConciertoInput

interface ConciertoRepository {
    suspend fun listar(ciudad: String? = null, artista: String? = null, precioMaximo: Double? = null): List<Concierto>
    suspend fun obtener(id: String): Concierto
    suspend fun guardar(input: ConciertoInput, id: String? = null): Concierto
    suspend fun eliminar(id: String)
}
