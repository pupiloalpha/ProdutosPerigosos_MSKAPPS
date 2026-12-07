package com.msk.produtosperigosos.telas.viewmodel

import com.msk.produtosperigosos.db.*

data class ProdutoUiState(
    val produto: Produto,
    val guia: Guia?,
    val distancia: Distancia?,
    val reageAgua: ReageAgua?,
    val risco: Risco?,
    val classe: Classe?,
    val subclasse: Subclasse?
)
