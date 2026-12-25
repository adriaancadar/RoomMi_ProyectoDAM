package com.example.proyecto_intermodular.datos

import com.example.proyecto_intermodular.conexion.UsuariosServicioApi
import com.example.proyecto_intermodular.modelo.Usuario

interface UsuarioRepositorio {
    suspend fun obtenerUsuarios(): List<Usuario>
    suspend fun insertarUsuario(usuario: Usuario): Usuario
}

class ConexionUsuarioRepositorio(
    private val usuariosServicioApi: UsuariosServicioApi
) : UsuarioRepositorio {
    override suspend fun obtenerUsuarios(): List<Usuario> = usuariosServicioApi.obtenerUsuarios()
    override suspend fun insertarUsuario(usuario: Usuario): Usuario = usuariosServicioApi.insertarUsuario(usuario)
}
