package com.msk.produtosperigosos.telas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import com.msk.produtosperigosos.db.Dados
import com.msk.produtosperigosos.db.ProdutoDB
import com.msk.produtosperigosos.telas.listas.PesquisaScreen
import com.msk.produtosperigosos.telas.viewmodel.ProdutoDetailViewModel
import com.msk.produtosperigosos.telas.viewmodel.ProdutoViewModelFactory

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun ProdutoListDetailScaffold(onMenuClick: () -> Unit = {}) {
    val navigator = rememberListDetailPaneScaffoldNavigator<Dados>()
    val scope = rememberCoroutineScope()
    val configuration = LocalConfiguration.current
    val isTablet = configuration.screenWidthDp >= 600

    NavigableListDetailPaneScaffold(
        navigator = navigator,
        listPane = {
            PesquisaScreen(
                onProdutoSelected = { produto ->
                    scope.launch {
                        navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, produto)
                    }
                },
                onMenuClick = onMenuClick,
                showTopBar = !isTablet
            )
        },
        detailPane = {
            val produto = navigator.currentDestination?.contentKey
            if (produto != null) {
                val context = LocalContext.current
                val dao = ProdutoDB.getDatabase(context).produtoDAO()
                
                val viewModel: ProdutoDetailViewModel = viewModel(
                    key = produto.id.toString(),
                    factory = ProdutoViewModelFactory(dao, produto.id)
                )

                ProdutoDetailScreen(
                    viewModel = viewModel,
                    onBack = if (!isTablet) { { scope.launch { navigator.navigateBack() } } } else null
                )
            } else {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Selecione um produto para ver os detalhes")
                }
            }
        }
    )
}
