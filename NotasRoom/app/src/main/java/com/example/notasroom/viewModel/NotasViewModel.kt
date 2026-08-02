package com.example.notas.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.notasroom.data.repository.AlunoRepository
import com.example.notasroom.model.AlunoUiState
import com.example.notasroom.model.AlunoCompleto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NotasViewModel(private val repository: AlunoRepository): ViewModel() {
    private val _uiState = MutableStateFlow(AlunoUiState())
    val uiState = _uiState.asStateFlow()

    val alunos: StateFlow<List<AlunoCompleto>> = repository.listar
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun atualizarCampo(fn: (AlunoUiState) -> AlunoUiState) {
        _uiState.update(fn)
    }

    fun limparFormulario() {
        _uiState.value = AlunoUiState()
    }

    fun editar(aluno: AlunoCompleto) {
        _uiState.value = AlunoUiState(
            id = aluno.id,
            nome = aluno.nome,
            nota1 = aluno.nota1.toString(),
            nota2 = aluno.nota2.toString(),
            emEdicao = true
        )
    }

    fun salvar() {
        val estado = _uiState.value
        val floatNota1 = estado.nota1.toFloatOrNull()
        val floatNota2 = estado.nota2.toFloatOrNull()

        if (estado.nome == "" || floatNota1 == null || floatNota2 == null) {
            return
        }

        val media = (floatNota1 + floatNota2) / 2

        viewModelScope.launch {
            val novoAluno = AlunoCompleto(
                estado.id,
                estado.nome,
                floatNota1,
                floatNota2,
                media,
                if (media > 6) "Aprovado" else if (media < 5) "Reprovado" else "Em recuperação"
            )
            if (estado.emEdicao) {
                repository.editar(novoAluno)
            } else {
                repository.cadastrar(novoAluno)
            }
            limparFormulario()
        }
    }

    fun deletar(aluno: AlunoCompleto) {
        limparFormulario()
        viewModelScope.launch {
            repository.remover(aluno)
        }
    }
}

class NotasViewModelFactory(private val repository: AlunoRepository): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotasViewModel::class.java)) {
            return NotasViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}