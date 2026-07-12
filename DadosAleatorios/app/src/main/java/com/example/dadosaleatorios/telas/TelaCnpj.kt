package com.example.dadosaleatorios.telas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dadosaleatorios.GerarDados

@Composable()
fun TelaCnpj() {
    var cnpj by remember { mutableStateOf("") }

    Column(
        Modifier.padding(15.dp).fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Gerar CNPJ Aleatório", fontSize = 20.sp)
        Button({ cnpj = GerarDados().gerarCNPJ() }) { Text("Gerar") }
        Text(cnpj)
    }
}
