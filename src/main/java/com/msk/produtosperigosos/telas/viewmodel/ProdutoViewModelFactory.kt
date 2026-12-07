package com.msk.produtosperigosos.telas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.msk.produtosperigosos.db.ProdutoDAO

class ProdutoViewModelFactory(
    private val dao: ProdutoDAO,
    private val id: Int
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProdutoDetailViewModel::class.java)) {
            return ProdutoDetailViewModel(dao, id) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
