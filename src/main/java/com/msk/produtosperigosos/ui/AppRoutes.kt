package com.msk.produtosperigosos.ui

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.msk.produtosperigosos.R

enum class AppRoutes(val route: String, @StringRes val titleRes: Int, val icon: ImageVector) {
    ROTULOS("rotulos", R.string.menu_rotulos, Icons.Filled.Book),
    CLASSES("classes", R.string.menu_classes, Icons.Filled.AutoAwesomeMotion),
    NUMERO_RISCO("numero_risco", R.string.menu_numeros, Icons.Filled.OilBarrel),
    PESQUISA("pesquisa", R.string.menu_pesquisa, Icons.Filled.ManageSearch),
    INFRACOES("infracoes", R.string.menu_infracoes, Icons.Filled.AssignmentTurnedIn),
    TELEFONES("telefones", R.string.menu_telefones, Icons.Filled.ContactPhone),
    SOBRE("sobre", R.string.menu_sobre, Icons.Filled.Info)
}