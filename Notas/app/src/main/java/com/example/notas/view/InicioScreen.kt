package com.example.notas.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.notas.viewModel.NotasViewModel

@Composable
fun InicioScreen(viewModel: NotasViewModel) {
    val alunos by viewModel.alunos.collectAsState()

    Column() {
        Column(
            Modifier.fillMaxWidth().padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            OutlinedTextField(
                value = viewModel.nome,
                onValueChange = { viewModel.nome = it },
                label = { Text("Nome") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.nota1,
                onValueChange = { viewModel.nota1 = it },
                label = { Text("Nota 1") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            OutlinedTextField(
                value = viewModel.nota2,
                onValueChange = { viewModel.nota2 = it },
                label = { Text("Nota 2") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            Button(
                { viewModel.cadastrar() },
            ) { Text("Cadastrar") }
        }

        LazyColumn(
            Modifier.fillMaxWidth().padding(15.dp)
        ) {
            items(alunos) { aluno ->
                Card(
                    Modifier.fillMaxWidth().padding(15.dp)
                ) {
                    Row(
                        Modifier.fillMaxWidth().padding(15.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column() {
                            Text("Nome: ${aluno.nome}", fontSize = 15.sp)
                            Text("Notas: ${aluno.nota1} e ${aluno.nota2}")
                            Text("Média: ${aluno.media}")
                            Text("Situação: ${aluno.situacao}")
                        }

                        IconButton( { viewModel.deletar(aluno.id) } ) {
                            Icon(Icons.Default.Delete, null)
                        }
                    }
                }
            }
        }
    }
}