package com.example.notas.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.notas.model.Aluno
import com.example.notas.model.AlunoCompleto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NotasViewModel {
    private val _alunos = MutableStateFlow<List<AlunoCompleto>>(emptyList())
    val alunos = _alunos.asStateFlow()

    private var idAtual = 0
    var nome by mutableStateOf("")
    var nota1 by mutableStateOf("")
    var nota2 by mutableStateOf("")

    fun cadastrar() {
        val floatNota1 = nota1.toFloatOrNull()
        val floatNota2 = nota2.toFloatOrNull()

        if (nome == "" || floatNota1 == null || floatNota2 == null) {
            return
        }

        val media = (floatNota1 + floatNota2) / 2
        val novoAluno = AlunoCompleto(
            idAtual,
            nome,
            floatNota1,
            floatNota2,
            media,
            if (media > 6) "Aprovado" else if (media < 5) "Reprovado" else "Em recuperação"
        )
        _alunos.update { listaAtual -> listaAtual + novoAluno }
        limparFormulario()
    }

    fun deletar(id: Int) {
        _alunos.update { listaAtual ->
            listaAtual.filter { aluno -> aluno.id != id }
        }
    }

    fun limparFormulario() {
        idAtual++
        nome = ""
        nota1 = ""
        nota2 = ""
    }

    fun obterQtdPorSituacao(situacao: String): Int {
        return _alunos.value.count { it.situacao == situacao }
    }
}