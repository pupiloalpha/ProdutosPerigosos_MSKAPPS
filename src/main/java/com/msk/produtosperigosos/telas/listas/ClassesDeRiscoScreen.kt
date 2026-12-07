package com.msk.produtosperigosos.telas.listas

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.msk.produtosperigosos.R
import com.msk.produtosperigosos.telas.viewmodel.ListaClasseDeRiscoViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassesDeRiscoScreen(
    viewModel: ListaClasseDeRiscoViewModel = viewModel(),
    onMenuClick: () -> Unit = {}
) {
    val navController = rememberNavController()
    val configuration = LocalConfiguration.current
    val isTablet = configuration.screenWidthDp >= 600

    if (isTablet) {
        val selectedPosition by viewModel.selectedPosition.collectAsState()
        Row(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(1f)) {
                ListaDeClasses(selectedPosition) { viewModel.selectClasse(it) }
            }
            Box(modifier = Modifier.weight(2f)) {
                DetalheSubClasseScreen(classeIndex = selectedPosition)
            }
        }
    } else {
        NavHost(navController, startDestination = "lista") {
            composable("lista") {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text(stringResource(id = R.string.menu_classes)) },
                            navigationIcon = {
                                IconButton(onClick = onMenuClick) {
                                    Icon(Icons.Default.Menu, contentDescription = "Menu")
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                ) { padding ->
                    Box(modifier = Modifier.padding(padding)) {
                        ListaDeClasses(0) { position ->
                            viewModel.selectClasse(position)
                            navController.navigate("detalhe/$position")
                        }
                    }
                }
            }
            composable(
                "detalhe/{position}",
                arguments = listOf(navArgument("position") { type = NavType.IntType })
            ) { backStackEntry ->
                val position = backStackEntry.arguments?.getInt("position") ?: 0
                DetalheSubClasseScreen(classeIndex = position, onBack = { navController.popBackStack() })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaDeClasses(selectedPosition: Int, onSelect: (Int) -> Unit) {
    val context = LocalContext.current
    val classes = remember { context.resources.getStringArray(R.array.nr_classe_risco) }
    
    val rotuloIds = remember {
        intArrayOf(
            R.drawable.rotulo_explosivo,
            R.drawable.rotulo_gas_inflamavel,
            R.drawable.rotulo_liquido_inflamavel,
            R.drawable.rotulo_solido_inflamavel,
            R.drawable.rotulo_oxidante,
            R.drawable.rotulo_toxico,
            R.drawable.rotulo_radioativo_veic,
            R.drawable.rotulo_corrosivo,
            R.drawable.rotulo_substancias_diversas
        )
    }

    LazyColumn {
        items(classes.size) { index ->
            ListItem(
                headlineContent = { Text(classes[index]) },
                leadingContent = {
                    Image(
                        painter = painterResource(id = rotuloIds[index]),
                        contentDescription = null,
                        modifier = Modifier.size(48.dp)
                    )
                },
                tonalElevation = if (index == selectedPosition) 4.dp else 0.dp,
                modifier = Modifier.clickable { onSelect(index) }
            )
        }
    }
}
