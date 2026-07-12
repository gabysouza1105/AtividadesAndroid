package com.example.dadosaleatorios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dadosaleatorios.rotas.NavGraph
import com.example.dadosaleatorios.rotas.Rotas
import com.example.dadosaleatorios.ui.theme.DadosAleatoriosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DadosAleatoriosTheme {
                Tela()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Tela() {
    val navController = rememberNavController()
    val rotaAtual = navController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        modifier = Modifier.safeDrawingPadding(),
        topBar = {
            TopAppBar({Text("Dados Aleatórios")})
        },
        bottomBar = {
            BottomAppBar {
                NavigationBar() {
                    NavigationBarItem(
                        selected = rotaAtual == Rotas.CPF,
                        onClick = { navController.navigate(Rotas.CPF) },
                        icon = { Icon(Icons.Default.Person, null) },
                    )
                    NavigationBarItem(
                        selected = rotaAtual == Rotas.CNPJ,
                        onClick = { navController.navigate(Rotas.CNPJ) },
                        icon = { Icon(Icons.Default.Business, null) }
                    )
                    NavigationBarItem(
                        selected = rotaAtual == Rotas.SENHA,
                        onClick = { navController.navigate(Rotas.SENHA) },
                        icon = { Icon(Icons.Default.Password, null) }
                    )
                }
            }
        }
    ) {
            espacamento -> NavGraph(navController, Modifier.padding(espacamento))
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DadosAleatoriosTheme {
        Tela()
    }
}