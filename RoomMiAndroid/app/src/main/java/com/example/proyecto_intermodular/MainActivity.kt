package com.example.proyecto_intermodular

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.proyecto_intermodular.ui.RoomMi
import com.example.proyecto_intermodular.ui.theme.Proyecto_IntermodularTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Proyecto_IntermodularTheme {
                RoomMi()
            }
        }
    }
}
