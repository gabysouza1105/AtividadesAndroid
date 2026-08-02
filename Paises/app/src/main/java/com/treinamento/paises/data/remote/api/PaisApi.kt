package com.treinamento.paises.data.remote.api

import com.treinamento.paises.data.remote.dto.PaisListResponseDto
import retrofit2.http.GET

interface PaisApi {
    @GET("countries/flag/images")
    suspend fun getPaises(): PaisListResponseDto
}