package com.example.proyecto_intermodular.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.proyecto_intermodular.R
import com.example.proyecto_intermodular.ui.theme.RosaRoomMi
import com.example.proyecto_intermodular.ui.theme.arrow_back
import com.example.proyecto_intermodular.ventanas.PantallaInicio
import com.example.proyecto_intermodular.ventanas.PantallaLogin
import com.example.proyecto_intermodular.ventanas.PantallaOlvidoContrasena
import com.example.proyecto_intermodular.ventanas.PantallaRegistro

enum class Pantallas(@StringRes val titulo: Int) {
    Login(titulo = R.string.Pantalla_Login),
    OlvidoPassword(titulo = R.string.Pantalla_RecuperarPassword),
    Registro(titulo = R.string.Pantalla_Registro),
    Inicio(titulo = R.string.Pantalla_Inicio)
}

@Composable
fun RoomMi(
    viewModel: UsuarioViewModel = viewModel(factory = UsuarioViewModel.Factory),
    navController: NavHostController = rememberNavController()
) {
    val pilaRetroceso by navController.currentBackStackEntryAsState()

    val pantallaActual = Pantallas.valueOf(
        pilaRetroceso?.destination?.route ?: Pantallas.Login.name
    )

    Scaffold(
        topBar = {
            // En el Login no mostramos la barra para que se vea el diseño completo
            if (pantallaActual != Pantallas.Login) {
                AppTopBar(
                    pantallaActual = pantallaActual,
                    puedeNavegarAtras = navController.previousBackStackEntry != null,
                    onNavegarAtras = {
                        viewModel.limpiarFormulario()
                        navController.navigateUp()
                    }
                )
            }
        }
    ) { innerPadding ->
        // Texto que se muestra debajo del botón según el estado del ViewModel
        val mensaje = when (val uiState = viewModel.usuarioUIState) {
            is UsuarioUIState.Cargando -> stringResource(R.string.cargando)
            is UsuarioUIState.Error -> stringResource(uiState.mensaje)
            is UsuarioUIState.RecuperarExito -> stringResource(R.string.recuperar_enviado)
            else -> null
        }

        NavHost(
            navController = navController,
            startDestination = Pantallas.Login.name
        ) {
            // Grafo de las rutas
            composable(route = Pantallas.Login.name) {
                PantallaLogin(
                    email = viewModel.email,
                    password = viewModel.password,
                    onEmailChange = { viewModel.actualizarEmail(it) },
                    onPasswordChange = { viewModel.actualizarPassword(it) },
                    onLoginClick = {
                        viewModel.iniciarSesion(
                            onExito = {
                                // Vamos a Inicio y quitamos el Login de la pila para no volver con Atrás
                                navController.navigate(Pantallas.Inicio.name) {
                                    popUpTo(Pantallas.Login.name) { inclusive = true }
                                }
                            }
                        )
                    },
                    onRegistroClick = {
                        viewModel.limpiarFormulario()
                        navController.navigate(Pantallas.Registro.name)
                    },
                    onRecuperarPasswordClick = {
                        viewModel.limpiarFormulario()
                        navController.navigate(Pantallas.OlvidoPassword.name)
                    },
                    mensaje = mensaje,
                    paddingInterno = innerPadding,
                    modifier = Modifier.fillMaxSize()
                )
            }
            composable(route = Pantallas.Registro.name) {
                PantallaRegistro(
                    nombre = viewModel.nombre,
                    email = viewModel.email,
                    password = viewModel.password,
                    repetirPassword = viewModel.repetirPassword,
                    onNombreChange = { viewModel.actualizarNombre(it) },
                    onEmailChange = { viewModel.actualizarEmail(it) },
                    onPasswordChange = { viewModel.actualizarPassword(it) },
                    onRepetirPasswordChange = { viewModel.actualizarRepetirPassword(it) },
                    onRegistrarseClick = {
                        viewModel.registrarUsuario(
                            onExito = {
                                navController.navigate(Pantallas.Inicio.name) {
                                    popUpTo(Pantallas.Login.name) { inclusive = true }
                                }
                            }
                        )
                    },
                    onIniciarSesionClick = {
                        viewModel.limpiarFormulario()
                        navController.popBackStack(Pantallas.Login.name, inclusive = false)
                    },
                    mensaje = mensaje,
                    paddingInterno = innerPadding,
                    modifier = Modifier.fillMaxSize()
                )
            }
            composable(route = Pantallas.OlvidoPassword.name) {
                PantallaOlvidoContrasena(
                    email = viewModel.email,
                    onEmailChange = { viewModel.actualizarEmail(it) },
                    onRestablecerClick = { viewModel.recuperarPassword() },
                    onReenviarClick = { viewModel.recuperarPassword() },
                    onIniciarSesionClick = {
                        viewModel.limpiarFormulario()
                        navController.popBackStack(Pantallas.Login.name, inclusive = false)
                    },
                    mensaje = mensaje,
                    paddingInterno = innerPadding,
                    modifier = Modifier.fillMaxSize()
                )
            }
            composable(route = Pantallas.Inicio.name) {
                PantallaInicio(
                    nombreUsuario = viewModel.usuarioActual?.nombre ?: "",
                    onCerrarSesionClick = {
                        viewModel.cerrarSesion()
                        navController.navigate(Pantallas.Login.name) {
                            popUpTo(Pantallas.Inicio.name) { inclusive = true }
                        }
                    },
                    paddingInterno = innerPadding,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    pantallaActual: Pantallas,
    puedeNavegarAtras: Boolean,
    onNavegarAtras: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(text = stringResource(id = pantallaActual.titulo)) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = RosaRoomMi,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White
        ),
        navigationIcon = {
            if (puedeNavegarAtras) {
                IconButton(onClick = onNavegarAtras) {
                    Icon(
                        imageVector = arrow_back,
                        contentDescription = stringResource(id = R.string.atras)
                    )
                }
            }
        },
        modifier = modifier
    )
}
