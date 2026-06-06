package com.example.alquileres

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.alquileres.ui.theme.AlquileresTheme
import com.example.alquileres.ui.theme.PantallaAlquiler

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AlquileresTheme {
                PantallaAlquiler()
            }
        }
    }
}