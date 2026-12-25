package com.example.proyecto_intermodular.ventanas

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyecto_intermodular.R
import com.example.proyecto_intermodular.ui.theme.Proyecto_IntermodularTheme

/*
 * Pantalla de Registro de RoomMi (solo la parte visual).
 * Pide los datos de la tabla Usuario: nombre, email y contraseña.
 * Igual que el login, no guarda ni comprueba nada: todo llega desde fuera.
 */
@Composable
fun PantallaRegistro(
    nombre: String,
    email: String,
    password: String,
    repetirPassword: String,
    onNombreChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRepetirPasswordChange: (String) -> Unit,
    onRegistrarseClick: () -> Unit,
    onIniciarSesionClick: () -> Unit,
    modifier: Modifier = Modifier,
    mensaje: String? = null,
    paddingInterno: PaddingValues = PaddingValues()
) {
    FondoRoomMi(modifier = modifier, paddingInterno = paddingInterno) {
        CabeceraRoomMi(
            titulo = stringResource(R.string.registro_titulo),
            descripcion = stringResource(R.string.registro_descripcion)
        )

        Spacer(modifier = Modifier.height(32.dp))

        CampoRoomMi(
            valor = nombre,
            onValorChange = onNombreChange,
            etiqueta = stringResource(R.string.registro_nombre),
            icono = R.drawable.ic_persona,
            tipoTeclado = KeyboardType.Text
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoRoomMi(
            valor = email,
            onValorChange = onEmailChange,
            etiqueta = stringResource(R.string.login_email),
            icono = R.drawable.ic_correo,
            tipoTeclado = KeyboardType.Email
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoRoomMi(
            valor = password,
            onValorChange = onPasswordChange,
            etiqueta = stringResource(R.string.login_password),
            icono = R.drawable.ic_candado,
            tipoTeclado = KeyboardType.Password,
            esPassword = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoRoomMi(
            valor = repetirPassword,
            onValorChange = onRepetirPasswordChange,
            etiqueta = stringResource(R.string.registro_repetir_password),
            icono = R.drawable.ic_candado,
            tipoTeclado = KeyboardType.Password,
            esPassword = true
        )

        Spacer(modifier = Modifier.height(32.dp))

        BotonRoomMi(texto = stringResource(R.string.registro_boton), onClick = onRegistrarseClick)

        MensajeRoomMi(mensaje = mensaje)

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = onIniciarSesionClick) {
            Text(
                text = stringResource(R.string.registro_ya_tengo_cuenta),
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaRegistroPreview() {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repetirPassword by remember { mutableStateOf("") }

    Proyecto_IntermodularTheme {
        PantallaRegistro(
            nombre = nombre,
            email = email,
            password = password,
            repetirPassword = repetirPassword,
            onNombreChange = { nombre = it },
            onEmailChange = { email = it },
            onPasswordChange = { password = it },
            onRepetirPasswordChange = { repetirPassword = it },
            onRegistrarseClick = {},
            onIniciarSesionClick = {}
        )
    }
}
