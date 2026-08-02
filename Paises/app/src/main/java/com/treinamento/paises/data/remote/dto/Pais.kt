package com.treinamento.paises.data.remote.dto

data class PaisListResponseDto(
    val data: List<Pais>
)

data class Pais(
    val name: String,
    val flag: String
)