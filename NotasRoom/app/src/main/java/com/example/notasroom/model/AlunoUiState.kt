package com.example.notasroom.model

data class AlunoUiState(
    val id: Int = 0,
    val nome: String = "",
    val nota1: String = "",
    val nota2: String = "",
    val emEdicao: Boolean = false
)

data class AlunoCompleto(
    val id: Int,
    val nome: String,
    val nota1: Float,
    val nota2: Float,
    val media: Float,
    val situacao: String
)