package com.example.notasroom.data.repository

import com.example.notasroom.model.AlunoCompleto
import kotlinx.coroutines.flow.Flow

interface AlunoRepository {
    val listar: Flow<List<AlunoCompleto>>
    suspend fun cadastrar(aluno: AlunoCompleto)
    suspend fun editar(aluno: AlunoCompleto)
    suspend fun remover(aluno: AlunoCompleto)
}