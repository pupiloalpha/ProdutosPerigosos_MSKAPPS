package com.msk.produtosperigosos.telas.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.msk.produtosperigosos.db.Classe
import com.msk.produtosperigosos.db.ProdutoDB
import com.msk.produtosperigosos.db.Subclasse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetalheSubClasseViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = ProdutoDB.getDatabase(application).produtoDAO()

    private val _classe = MutableStateFlow<Classe?>(null)
    val classe: StateFlow<Classe?> = _classe

    private val _subclasses = MutableStateFlow<List<Subclasse>>(emptyList())
    val subclasses: StateFlow<List<Subclasse>> = _subclasses

    fun loadData(classeId: Int) {
        viewModelScope.launch {
            _classe.value = dao.buscarClassePorId(classeId)
            _subclasses.value = dao.buscarSubclassesPorClasseId(classeId)
        }
    }
}
