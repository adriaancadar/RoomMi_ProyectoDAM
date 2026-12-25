package com.example.proyecto_intermodular.ventanas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyecto_intermodular.R
import com.example.proyecto_intermodular.ui.theme.Proyecto_IntermodularTheme

/*
 * Pantalla de Recuperar contraseña de RoomMi (solo la parte visual),
 * basada en la ventana RecuperarPassword de la aplicación de escritorio.
 */
@Composable
fun PantallaOlvidoContrasena(
    email: String,
    onEmailChange: (String) -> Unit,
    onRestablecerClick: () -> Unit,
    onReenviarClick: () -> Unit,
    onIniciarSesionClick: () -> Unit,
    modifier: Modifier = Modifier,
    mensaje: String? = null,
    paddingInterno: PaddingValues = PaddingValues()
) {
    FondoRoomMi(modifier = modifier, paddingInterno = paddingInterno) {
        CabeceraRoomMi(
            titulo = stringResource(R.string.recuperar_titulo),
            descripcion = stringResource(R.string.recuperar_descripcion)
        )

        Spacer(modifier = Modifier.height(32.dp))

        CampoRoomMi(
            valor = email,
            onValorChange = onEmailChange,
            etiqueta = stringResource(R.string.login_email),
            icono = R.drawable.ic_correo,
            tipoTeclado = KeyboardType.Email
        )

        Spacer(modifier = Modifier.height(32.dp))

        BotonRoomMi(texto = stringResource(R.string.recuperar_boton), onClick = onRestablecerClick)

        MensajeRoomMi(mensaje = mensaje)

        Spacer(modifier = Modifier.height(16.dp))

        // ¿No has recibido ningún correo? Reenviar
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.recuperar_no_recibido),
                color = Color.White,
                textAlign = TextAlign.Center
            )
            TextButton(onClick = onReenviarClick) {
                Text(
                    text = stringResource(R.string.recuperar_reenviar),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        TextButton(onClick = onIniciarSesionClick) {
            Text(
                text = stringResource(R.string.recuperar_volver_login),
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaOlvidoContrasenaPreview() {
    var email by remember { mutableStateOf("") }

    Proyecto_IntermodularTheme {
        PantallaOlvidoContrasena(
            email = email,
            onEmailChange = { email = it },
            onRestablecerClick = {},
            onReenviarClick = {},
            onIniciarSesionClick = {}
        )
    }
}
