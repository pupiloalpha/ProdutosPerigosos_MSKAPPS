package com.msk.produtosperigosos.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp

@Composable
fun getGridCellsCount(): Int {
    val configuration = LocalConfiguration.current
    return if (configuration.screenWidthDp >= 900) 3 else if (configuration.screenWidthDp >= 600) 2 else 1
}
