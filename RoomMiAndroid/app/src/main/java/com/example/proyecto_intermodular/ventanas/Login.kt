package com.example.proyecto_intermodular.ventanas

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_intermodular.R
import com.example.proyecto_intermodular.ui.theme.NaranjaBoton
import com.example.proyecto_intermodular.ui.theme.NegroTransparente
import com.example.proyecto_intermodular.ui.theme.Proyecto_IntermodularTheme
import com.example.proyecto_intermodular.ui.theme.RojoRoomMi
import com.example.proyecto_intermodular.ui.theme.RosaTransparente

/*
 * Pantalla de Login de RoomMi (solo la parte visual).
 *
 * La pantalla no guarda ni comprueba nada: recibe el email y la contraseña
 * desde fuera y avisa con las funciones onXxx cuando el usuario escribe o
 * pulsa un botón. Así se puede conectar después a un ViewModel sin tocar el diseño.
 */
@Composable
fun PantallaLogin(
    email: String,
    password: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLoginClick: () -> Unit,
    onRegistroClick: () -> Unit,
    onRecuperarPasswordClick: () -> Unit,
    modifier: Modifier = Modifier,
    mensaje: String? = null,
    paddingInterno: PaddingValues = PaddingValues()
) {
    FondoRoomMi(modifier = modifier, paddingInterno = paddingInterno) {
        CabeceraRoomMi(
            titulo = stringResource(R.string.login_bienvenido),
            descripcion = stringResource(R.string.login_descripcion)
        )

        Spacer(modifier = Modifier.height(32.dp))

        CampoRoomMi(
            valor = email,
            onValorChange = onEmailChange,
            etiqueta = stringResource(R.string.login_email),
            icono = R.drawable.ic_persona,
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

        Spacer(modifier = Modifier.height(32.dp))

        BotonRoomMi(texto = stringResource(R.string.login_boton), onClick = onLoginClick)

        MensajeRoomMi(mensaje = mensaje)

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            TextButton(onClick = onRegistroClick) {
                Text(
                    text = stringResource(R.string.login_sin_cuenta),
                    color = Color.White
                )
            }
            TextButton(onClick = onRecuperarPasswordClick) {
                Text(
                    text = stringResource(R.string.login_recuperar_password),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/*
 * Elementos comunes de RoomMi. Los usan también Registro.kt, OlvidoPassword.kt e Inicio.kt
 * para que las tres pantallas se vean iguales.
 */

// Fondo con la imagen de RoomMi, el degradado y una columna centrada con scroll
@Composable
fun FondoRoomMi(
    modifier: Modifier = Modifier,
    paddingInterno: PaddingValues = PaddingValues(),
    contenido: @Composable ColumnScope.() -> Unit
) {
    Box(modifier = modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.fondo_roommi),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Capa de color: oscuro arriba y rosa RoomMi abajo, para que se lea el texto
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(NegroTransparente, RosaTransparente)))
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 32.dp, vertical = 24.dp),
            content = contenido
        )
    }
}

// Título, nombre "RoomMi", logo y texto explicativo
@Composable
fun CabeceraRoomMi(titulo: String, descripcion: String) {
    Text(
        text = titulo,
        color = Color.White,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )
    Text(
        text = stringResource(R.string.login_nombre_app),
        color = RojoRoomMi,
        fontSize = 52.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = 8.sp
    )

    Spacer(modifier = Modifier.height(16.dp))

    Image(
        painter = painterResource(R.drawable.logo_roommi),
        contentDescription = stringResource(R.string.login_logo),
        modifier = Modifier.size(96.dp)
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = descripcion,
        color = Color.White,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        textAlign = TextAlign.Center
    )
}

// Campo de texto redondeado, blanco y con icono
@Composable
fun CampoRoomMi(
    valor: String,
    onValorChange: (String) -> Unit,
    etiqueta: String,
    @DrawableRes icono: Int,
    tipoTeclado: KeyboardType,
    esPassword: Boolean = false
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onValorChange,
        label = { Text(etiqueta) },
        leadingIcon = {
            Icon(
                painter = painterResource(icono),
                contentDescription = null
            )
        },
        singleLine = true,
        visualTransformation = if (esPassword) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = tipoTeclado),
        shape = RoundedCornerShape(50),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color.White,
            unfocusedBorderColor = Color.White,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedLabelColor = Color.White,
            unfocusedLabelColor = Color.White,
            focusedLeadingIconColor = Color.White,
            unfocusedLeadingIconColor = Color.White,
            cursorColor = Color.White
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

// Mensaje de error o de aviso debajo del botón (no se dibuja si es null)
@Composable
fun MensajeRoomMi(mensaje: String?) {
    if (mensaje != null) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = mensaje,
            color = Color.White,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(NegroTransparente, RoundedCornerShape(16.dp))
                .padding(12.dp)
        )
    }
}

// Botón principal naranja y redondeado
@Composable
fun BotonRoomMi(texto: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = NaranjaBoton,
            contentColor = Color.White
        ),
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
    ) {
        Text(
            text = texto,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaLoginPreview() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Proyecto_IntermodularTheme {
        PantallaLogin(
            email = email,
            password = password,
            onEmailChange = { email = it },
            onPasswordChange = { password = it },
            onLoginClick = {},
            onRegistroClick = {},
            onRecuperarPasswordClick = {}
        )
    }
}
