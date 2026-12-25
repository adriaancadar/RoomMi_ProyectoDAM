package com.example.proyecto_intermodular.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Usuario de RoomMi (tabla Usuario de la base de datos)
@Serializable
data class Usuario(
    @SerialName(value = "id")
    val id: String = "",
    @SerialName(value = "nombre")
    val nombre: String,
    @SerialName(value = "email")
    val email: String,
    @SerialName(value = "contrasena")
    val contrasena: String,
    @SerialName(value = "puntuacion")
    val puntuacion: Int? = null,
    @SerialName(value = "rol")
    val rol: String = "INQUILINO"
)
