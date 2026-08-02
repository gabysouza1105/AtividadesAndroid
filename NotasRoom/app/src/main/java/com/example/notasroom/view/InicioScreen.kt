package com.example.notasroom.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.notas.viewModel.NotasViewModel

@Composable
fun InicioScreen(viewModel: NotasViewModel) {
    val alunos by viewModel.alunos.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    Column() {
        Column(
            Modifier.safeDrawingPadding().fillMaxWidth().padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Text(
                text = if (uiState.emEdicao) "Editar" else "Cadastrar",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(15.dp))

            OutlinedTextField(
                value = uiState.nome,
                onValueChange = { valor -> viewModel.atualizarCampo { it.copy(nome = valor) } },
                label = { Text("Nome") },
                modifier = Modifier.fillMaxWidth().focusRequester(focusRequester)
            )

            OutlinedTextField(
                value = uiState.nota1,
                onValueChange = { valor -> viewModel.atualizarCampo { it.copy(nota1 = valor) } },
                label = { Text("Nota 1") },
                modifier = Modifier.fillMaxWidth().focusRequester(focusRequester),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            OutlinedTextField(
                value = uiState.nota2,
                onValueChange = { valor -> viewModel.atualizarCampo { it.copy(nota2 = valor) } },
                label = { Text("Nota 2") },
                modifier = Modifier.fillMaxWidth().focusRequester(focusRequester),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            Spacer(Modifier.height(15.dp))

            Row {
                Button(
                    onClick = {
                        viewModel.salvar()
                        focusManager.clearFocus()
                    },
                    modifier = Modifier.weight(1f)
                ) { Text("Salvar") }

                if (uiState.emEdicao) {
                    Spacer(Modifier.height(15.dp))
                    OutlinedButton(
                        onClick = {
                            viewModel.limparFormulario()
                            focusManager.clearFocus()
                        },
                        modifier = Modifier.weight(1f)
                    ) { Text("Cancelar") }
                }
            }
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

                        Row {
                            IconButton( {
                                viewModel.editar(aluno)
                                focusManager.clearFocus()
                            } ) {
                                Icon(Icons.Default.Edit, null)
                            }
                            IconButton( {
                                viewModel.deletar(aluno)
                                focusManager.clearFocus()
                            } ) {
                                Icon(Icons.Default.Delete, null)
                            }
                        }
                    }
                }
            }
        }
    }
}