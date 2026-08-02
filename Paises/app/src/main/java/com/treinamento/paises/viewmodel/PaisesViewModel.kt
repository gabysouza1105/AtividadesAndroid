package com.treinamento.paises.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treinamento.paises.data.remote.RetrofitInstance
import com.treinamento.paises.data.remote.dto.Pais
import com.treinamento.paises.data.remote.service.PaisService
import com.treinamento.paises.data.repository.PaisRepository
import kotlinx.coroutines.launch

class PaisesViewModel: ViewModel() {
    private val _service = PaisService(RetrofitInstance.api)
    private val _repository = PaisRepository(_service)
    var paises by mutableStateOf<List<Pais>>(emptyList())
    var isLoading by mutableStateOf(false)

    init {
        loadPaises()
    }

    private fun loadPaises() {
        viewModelScope.launch {
            try {
                isLoading = true
                paises = _repository.getPaises()
            } finally {
                isLoading = false
            }
        }
    }
}