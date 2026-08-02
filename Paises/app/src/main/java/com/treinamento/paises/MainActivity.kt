package com.treinamento.paises

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.treinamento.paises.ui.theme.PaisesTheme
import com.treinamento.paises.view.PaisesScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PaisesTheme {
                PaisesScreen()
            }
        }
    }
}