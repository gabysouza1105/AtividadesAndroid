package com.example.dadosaleatorios.rotas

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.dadosaleatorios.telas.TelaCnpj
import com.example.dadosaleatorios.telas.TelaCpf
import com.example.dadosaleatorios.telas.TelaSenha

@Composable
fun NavGraph(navHostController: NavHostController, modifier: Modifier) {
    NavHost(navHostController, Rotas.CPF, modifier = modifier) {
        composable(Rotas.CPF) { TelaCpf() }
        composable(Rotas.CNPJ) { TelaCnpj() }
        composable(Rotas.SENHA) { TelaSenha() }
    }
}