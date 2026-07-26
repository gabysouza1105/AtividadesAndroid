package com.example.notas.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.notas.view.InicioScreen
import com.example.notas.view.SituacaoScreen
import com.example.notas.viewModel.NotasViewModel

@Composable
fun NavGraph(navHostController: NavHostController, modifier: Modifier) {
    val viewModel = NotasViewModel()

    NavHost(navHostController, Rotas.INICIO, modifier = modifier) {
        composable(Rotas.INICIO) { InicioScreen(viewModel) }
        composable(Rotas.SITUACAO) { SituacaoScreen(viewModel) }
    }
}