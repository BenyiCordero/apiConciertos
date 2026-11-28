package com.utl.conciertos.data.remote

import com.utl.conciertos.data.remote.dto.ConciertoDto
import com.utl.conciertos.data.remote.dto.ConciertoRequestDto
import com.utl.conciertos.data.remote.dto.LoginRequestDto
import com.utl.conciertos.data.remote.dto.UsuarioRequestDto
import com.utl.conciertos.data.remote.dto.UsuarioResponseDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("api/v1/conciertos")
    suspend fun listarConciertos(
        @Query("ciudad") ciudad: String? = null,
        @Query("artista") artista: String? = null,
        @Query("precioMaximo") precioMaximo: Double? = null
    ): List<ConciertoDto>

    @GET("api/v1/conciertos/{id}")
    suspend fun obtenerConcierto(@Path("id") id: String): ConciertoDto

    @POST("api/v1/conciertos")
    suspend fun crearConcierto(@Body request: ConciertoRequestDto): ConciertoDto

    @PUT("api/v1/conciertos/{id}")
    suspend fun actualizarConcierto(
        @Path("id") id: String,
        @Body request: ConciertoRequestDto
    ): ConciertoDto

    @DELETE("api/v1/conciertos/{id}")
    suspend fun eliminarConcierto(@Path("id") id: String)

    @POST("api/v1/usuarios/registro")
    suspend fun registrarUsuario(@Body request: UsuarioRequestDto): UsuarioResponseDto

    @POST("api/v1/usuarios/login")
    suspend fun iniciarSesion(@Body request: LoginRequestDto): UsuarioResponseDto
}
