package com.example.notasroom.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AlunoDao {
    @Query("SELECT * FROM alunos")
    fun listar(): Flow<List<AlunoEntity>>

    @Insert
    suspend fun cadastrar(pessoa: AlunoEntity)

    @Update
    suspend fun editar(pessoa: AlunoEntity)

    @Delete
    suspend fun remover(pessoa: AlunoEntity)
}