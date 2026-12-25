package com.example.proyecto_intermodular.conexion

import com.example.proyecto_intermodular.modelo.Usuario
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface UsuariosServicioApi {
    @GET("usuarios")
    suspend fun obtenerUsuarios(): List<Usuario>

    @POST("usuarios")
    suspend fun insertarUsuario(
        @Body usuario: Usuario
    ): Usuario
}
