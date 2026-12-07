package com.msk.produtosperigosos.db

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Dados(
    val id: Int,
    val numeroONU: String,
    val descricao: String,
    val guiaRisco: String,
    val classeRisco: String,
    val numeroRisco: String
) : Parcelable
