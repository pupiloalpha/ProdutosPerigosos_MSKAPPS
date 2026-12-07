package com.msk.produtosperigosos.telas.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ListaClasseDeRiscoViewModel : ViewModel() {
    private val _selectedPosition = MutableStateFlow(0)
    val selectedPosition: StateFlow<Int> = _selectedPosition

    fun selectClasse(position: Int) {
        _selectedPosition.value = position
    }
}