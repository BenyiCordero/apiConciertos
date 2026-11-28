package com.utl.conciertos

import com.utl.conciertos.data.remote.ApiClient
import com.utl.conciertos.data.repository.ConciertoRepositoryImpl
import com.utl.conciertos.data.repository.UsuarioRepositoryImpl
import com.utl.conciertos.domain.repository.ConciertoRepository
import com.utl.conciertos.domain.repository.UsuarioRepository

object AppContainer {
    private val api = ApiClient.api
    val conciertoRepository: ConciertoRepository = ConciertoRepositoryImpl(api)
    val usuarioRepository: UsuarioRepository = UsuarioRepositoryImpl(api)
}
