package com.msk.produtosperigosos.telas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.msk.produtosperigosos.db.ProdutoDAO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProdutoDetailViewModel(
    private val dao: ProdutoDAO,
    private val produtoId: Int
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProdutoUiState?>(null)
    val uiState: StateFlow<ProdutoUiState?> = _uiState

    init {
        viewModelScope.launch {
            val produto = dao.buscarProdutoPorId(produtoId)
            if (produto != null) {
                val guia = dao.buscarGuiaPorId(produto.guiaRisco)
                val dist = dao.buscarDistanciaPorOnu(produto.numeroONU)
                val reage = dao.buscarReageAguaPorOnu(produto.numeroONU)
                val risco = dao.buscarRiscoPorCodigo(produto.numeroRisco)
                
                // Determinar código da classe e subclasse conforme regra:
                // Se contiver ponto, antes do ponto é classe, o valor total é subclasse.
                // Se não contiver ponto, o valor é a classe.
                val ehSubclasse = produto.classeRisco.contains(".")
                val classeCodigo = if (ehSubclasse) produto.classeRisco.substringBefore(".") else produto.classeRisco
                
                val classe = dao.buscarClassePorCodigo(classeCodigo)
                val subclasse = if (ehSubclasse) dao.buscarSubclassePorCodigo(produto.classeRisco) else null
                
                _uiState.value = ProdutoUiState(produto, guia, dist, reage, risco, classe, subclasse)
            }
        }
    }
}
