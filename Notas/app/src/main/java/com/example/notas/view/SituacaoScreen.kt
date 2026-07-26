package com.example.notas.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.notas.viewModel.NotasViewModel

@Composable
fun SituacaoScreen(viewModel: NotasViewModel) {
    Column(
        Modifier.padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        Text("Aprovados: ${viewModel.obterQtdPorSituacao("Aprovado")}", fontSize = 15.sp, color = Color(0xFF06AD48))
        Text("Em recuperação: ${viewModel.obterQtdPorSituacao("Em recuperação")}", fontSize = 15.sp, color = Color(0xFFC57904))
        Text("Reprovados: ${viewModel.obterQtdPorSituacao("Reprovado")}", fontSize = 15.sp, color = Color(0xFFBB0606))
    }
}