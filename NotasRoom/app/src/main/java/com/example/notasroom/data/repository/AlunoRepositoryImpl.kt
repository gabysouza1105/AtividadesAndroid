package com.example.notasroom.data.repository

import com.example.notasroom.data.local.AlunoDao
import com.example.notasroom.data.local.AlunoEntity
import com.example.notasroom.model.AlunoCompleto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AlunoRepositoryImpl(private val dao: AlunoDao): AlunoRepository {
    override val listar: Flow<List<AlunoCompleto>> = dao.listar().map { lista -> lista.map { it.toModel() } }

    override suspend fun cadastrar(aluno: AlunoCompleto) {
        dao.cadastrar(aluno.toEntity())
    }

    override suspend fun editar(aluno: AlunoCompleto) {
        dao.editar(aluno.toEntity())
    }

    override suspend fun remover(aluno: AlunoCompleto) {
        dao.remover(aluno.toEntity())
    }
}

private fun AlunoEntity.toModel() = AlunoCompleto(
    id = id,
    nome = nome,
    nota1 = nota1,
    nota2 = nota2,
    media = media,
    situacao = situacao
)

private fun AlunoCompleto.toEntity() = AlunoEntity(
    id = id,
    nome = nome,
    nota1 = nota1,
    nota2 = nota2,
    media = media,
    situacao = situacao
)