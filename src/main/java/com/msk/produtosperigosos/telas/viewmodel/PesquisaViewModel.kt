package com.msk.produtosperigosos.telas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.msk.produtosperigosos.db.Produto
import com.msk.produtosperigosos.db.ProdutoDAO
import com.msk.produtosperigosos.db.ReageAgua
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PesquisaViewModel(private val dao: ProdutoDAO) : ViewModel() {
    private val _produtos = MutableStateFlow<List<Produto>>(emptyList())
    val produtos: StateFlow<List<Produto>> = _produtos

    fun pesquisar(query: String) {
        viewModelScope.launch {
            val q = if (query.isEmpty()) "%" else "%$query%"
            _produtos.value = dao.pesquisarProdutos(q)
        }
    }

    suspend fun buscarDadosAdicionais(onu: String): ReageAgua? {
        return dao.buscarReageAguaPorOnu(onu)
    }
}
