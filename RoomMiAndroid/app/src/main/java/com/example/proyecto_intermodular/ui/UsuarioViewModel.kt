package com.example.proyecto_intermodular.ui

import android.util.Log
import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.proyecto_intermodular.R
import com.example.proyecto_intermodular.RoomMiAplicacion
import com.example.proyecto_intermodular.datos.UsuarioRepositorio
import com.example.proyecto_intermodular.modelo.Usuario
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface UsuarioUIState {
    object Inicio : UsuarioUIState
    object Cargando : UsuarioUIState
    data class LoginExito(val usuario: Usuario) : UsuarioUIState
    data class RegistroExito(val usuario: Usuario) : UsuarioUIState
    object RecuperarExito : UsuarioUIState
    data class Error(@StringRes val mensaje: Int) : UsuarioUIState
}

class UsuarioViewModel(private val usuarioRepositorio: UsuarioRepositorio) : ViewModel() {
    var usuarioUIState: UsuarioUIState by mutableStateOf(UsuarioUIState.Inicio)
        private set

    // Usuario que ha iniciado sesión (null si no hay nadie)
    var usuarioActual: Usuario? by mutableStateOf(null)
        private set

    // Lo que el usuario escribe en los campos de las pantallas
    var nombre by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var repetirPassword by mutableStateOf("")
        private set

    fun actualizarNombre(valor: String) { nombre = valor }
    fun actualizarEmail(valor: String) { email = valor }
    fun actualizarPassword(valor: String) { password = valor }
    fun actualizarRepetirPassword(valor: String) { repetirPassword = valor }

    // Se llama al cambiar de pantalla para no arrastrar mensajes ni contraseñas
    fun limpiarFormulario() {
        nombre = ""
        password = ""
        repetirPassword = ""
        usuarioUIState = UsuarioUIState.Inicio
    }

    fun iniciarSesion(onExito: () -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            usuarioUIState = UsuarioUIState.Error(R.string.error_campos_vacios)
            return
        }
        viewModelScope.launch {
            usuarioUIState = UsuarioUIState.Cargando
            usuarioUIState = try {
                val usuario = buscarPorEmail(email)
                if (usuario != null && usuario.contrasena == password) {
                    usuarioActual = usuario
                    onExito()
                    UsuarioUIState.LoginExito(usuario)
                } else {
                    UsuarioUIState.Error(R.string.error_login_incorrecto)
                }
            } catch (e: IOException) {
                Log.e("RoomMi", "Error de conexión con json-server", e)
                UsuarioUIState.Error(R.string.error_conexion)
            } catch (e: HttpException) {
                Log.e("RoomMi", "Error HTTP del servidor", e)
                UsuarioUIState.Error(R.string.error_conexion)
            }
        }
    }

    fun registrarUsuario(onExito: () -> Unit) {
        val error = when {
            nombre.isBlank() || email.isBlank() || password.isBlank() || repetirPassword.isBlank() -> R.string.error_campos_vacios
            !email.contains("@") -> R.string.error_email_no_valido
            password.length < 4 -> R.string.error_password_corta
            password != repetirPassword -> R.string.error_password_distinta
            else -> null
        }
        if (error != null) {
            usuarioUIState = UsuarioUIState.Error(error)
            return
        }
        viewModelScope.launch {
            usuarioUIState = UsuarioUIState.Cargando
            usuarioUIState = try {
                if (buscarPorEmail(email) != null) {
                    UsuarioUIState.Error(R.string.error_email_existe)
                } else {
                    val usuarioInsertado = usuarioRepositorio.insertarUsuario(
                        Usuario(
                            nombre = nombre.trim(),
                            email = email.trim(),
                            contrasena = password
                        )
                    )
                    usuarioActual = usuarioInsertado
                    onExito()
                    UsuarioUIState.RegistroExito(usuarioInsertado)
                }
            } catch (e: IOException) {
                Log.e("RoomMi", "Error de conexión con json-server", e)
                UsuarioUIState.Error(R.string.error_conexion)
            } catch (e: HttpException) {
                Log.e("RoomMi", "Error HTTP del servidor", e)
                UsuarioUIState.Error(R.string.error_conexion)
            }
        }
    }

    // json-server no envía correos: comprobamos que el email existe y mostramos el aviso
    fun recuperarPassword() {
        if (email.isBlank()) {
            usuarioUIState = UsuarioUIState.Error(R.string.error_campos_vacios)
            return
        }
        viewModelScope.launch {
            usuarioUIState = UsuarioUIState.Cargando
            usuarioUIState = try {
                if (buscarPorEmail(email) != null) {
                    UsuarioUIState.RecuperarExito
                } else {
                    UsuarioUIState.Error(R.string.error_email_no_existe)
                }
            } catch (e: IOException) {
                Log.e("RoomMi", "Error de conexión con json-server", e)
                UsuarioUIState.Error(R.string.error_conexion)
            } catch (e: HttpException) {
                Log.e("RoomMi", "Error HTTP del servidor", e)
                UsuarioUIState.Error(R.string.error_conexion)
            }
        }
    }

    fun cerrarSesion() {
        usuarioActual = null
        email = ""
        limpiarFormulario()
    }

    private suspend fun buscarPorEmail(email: String): Usuario? =
        usuarioRepositorio.obtenerUsuarios().find { it.email.equals(email.trim(), ignoreCase = true) }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val aplicacion = (this[APPLICATION_KEY] as RoomMiAplicacion)
                val usuarioRepositorio = aplicacion.contenedor.usuarioRepositorio
                UsuarioViewModel(usuarioRepositorio = usuarioRepositorio)
            }
        }
    }
}
