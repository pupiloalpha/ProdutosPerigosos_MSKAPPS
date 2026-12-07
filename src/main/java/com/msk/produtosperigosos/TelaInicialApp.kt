package com.msk.produtosperigosos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import com.msk.produtosperigosos.telas.MainScreen
import com.msk.produtosperigosos.ui.theme.ProdutosPerigososTheme

class TelaInicialApp : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        
        // Removemos o WindowCompat.setDecorFitsSystemWindows(window, false)
        // se quisermos que o sistema gerencie as barras de status automaticamente
        // conforme o comportamento original (XML).
        
        setContent {
            ProdutosPerigososTheme {
                MainScreenWrapper()
            }
        }
    }

    @Composable
    fun MainScreenWrapper() {
        MainScreen(this)
    }
}
