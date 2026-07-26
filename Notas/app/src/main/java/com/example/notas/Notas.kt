package com.example.notas

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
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
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.notas.navigation.NavGraph
import com.example.notas.navigation.Rotas

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Notas() {
    val navController = rememberNavController()
    val rotaAtual = navController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar({Text("App")})
        },
        bottomBar = {
            BottomAppBar {
                NavigationBar() {
                    NavigationBarItem(
                        selected = rotaAtual == Rotas.INICIO,
                        onClick = { navController.navigate(Rotas.INICIO) },
                        icon = { Icon(Icons.Default.Home, "Inicio") },
                        label = { Text("Início") }
                    )
                    NavigationBarItem(
                        selected = rotaAtual == Rotas.SITUACAO,
                        onClick = { navController.navigate(Rotas.SITUACAO) },
                        icon = { Icon(Icons.Default.BarChart, "Situação") },
                        label = { Text("Situação") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavGraph(navController, Modifier.padding(innerPadding))
    }
}