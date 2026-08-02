package com.treinamento.paises.data.repository

import com.treinamento.paises.data.remote.dto.Pais
import com.treinamento.paises.data.remote.service.PaisService

class PaisRepository(private val service: PaisService) {
    suspend fun getPaises(): List<Pais> {
        return service.getPaises()
    }
}