package com.example.notas.model

data class Aluno(
    val id: Int,
    var nome: String = "",
    var nota1: String = "",
    var nota2: String = ""
)

data class AlunoCompleto(
    val id: Int,
    val nome: String,
    val nota1: Float,
    val nota2: Float,
    val media: Float,
    val situacao: String
)