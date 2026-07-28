package com.example.notasroom.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "alunos")
data class AlunoEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nome: String,
    val nota1: Float,
    val nota2: Float,
    val media: Float,
    val situacao: String
)