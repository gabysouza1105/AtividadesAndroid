package com.treinamento.paises.data.remote.service

import com.treinamento.paises.data.remote.api.PaisApi
import com.treinamento.paises.data.remote.dto.Pais

class PaisService(private val api: PaisApi) {
    suspend fun getPaises(): List<Pais> {
        val retorno = api.getPaises()
        return retorno.data
    }
}