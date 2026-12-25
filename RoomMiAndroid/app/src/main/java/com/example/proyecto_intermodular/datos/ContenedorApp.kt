package com.example.proyecto_intermodular.datos

import com.example.proyecto_intermodular.conexion.UsuariosServicioApi
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface ContenedorApp {
    val usuarioRepositorio: UsuarioRepositorio
}

class RoomMiContenedorApp : ContenedorApp {

    private val baseUrl = "http://10.0.2.2:3000"

    private val json = Json { ignoreUnknownKeys = true }

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

    private val servicioRetrofit: UsuariosServicioApi by lazy {
        retrofit.create(UsuariosServicioApi::class.java)
    }

    override val usuarioRepositorio: UsuarioRepositorio by lazy {
        ConexionUsuarioRepositorio(servicioRetrofit)
    }
}
