package com.example.proyecto_intermodular

import android.app.Application
import com.example.proyecto_intermodular.datos.ContenedorApp
import com.example.proyecto_intermodular.datos.RoomMiContenedorApp

class RoomMiAplicacion : Application() {
    lateinit var contenedor: ContenedorApp
    override fun onCreate() {
        super.onCreate()
        contenedor = RoomMiContenedorApp()
    }
}
