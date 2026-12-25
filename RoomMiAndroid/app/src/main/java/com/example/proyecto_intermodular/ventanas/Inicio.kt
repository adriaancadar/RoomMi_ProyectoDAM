package com.example.proyecto_intermodular.ventanas

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyecto_intermodular.R
import com.example.proyecto_intermodular.ui.theme.Proyecto_IntermodularTheme

/*
 * Pantalla provisional a la que se llega al iniciar sesión o registrarse.
 * Más adelante aquí irá la lista de habitaciones.
 */
@Composable
fun PantallaInicio(
    nombreUsuario: String,
    onCerrarSesionClick: () -> Unit,
    modifier: Modifier = Modifier,
    paddingInterno: PaddingValues = PaddingValues()
) {
    FondoRoomMi(modifier = modifier, paddingInterno = paddingInterno) {
        CabeceraRoomMi(
            titulo = stringResource(R.string.inicio_hola, nombreUsuario),
            descripcion = stringResource(R.string.inicio_descripcion)
        )

        Spacer(modifier = Modifier.height(32.dp))

        BotonRoomMi(texto = stringResource(R.string.inicio_cerrar_sesion), onClick = onCerrarSesionClick)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaInicioPreview() {
    Proyecto_IntermodularTheme {
        PantallaInicio(nombreUsuario = "María", onCerrarSesionClick = {})
    }
}
