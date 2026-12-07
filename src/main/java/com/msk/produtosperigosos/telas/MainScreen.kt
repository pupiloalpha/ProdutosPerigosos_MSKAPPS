package com.msk.produtosperigosos.telas

import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.msk.produtosperigosos.R
import com.msk.produtosperigosos.telas.listas.ClassesDeRiscoScreen
import com.msk.produtosperigosos.telas.listas.InfracoesScreen
import com.msk.produtosperigosos.telas.listas.NumeroRiscoScreen
import com.msk.produtosperigosos.ui.AppRoutes
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(activity: ComponentActivity) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var selectedRoute by remember { mutableStateOf<AppRoutes?>(null) }
    
    BackHandler(enabled = selectedRoute != null) {
        selectedRoute = null
    }

    var isDetailScreen by remember { mutableStateOf(false) }

    val isTablet = activity.resources.configuration.screenWidthDp >= 600
    val title = selectedRoute?.let { stringResource(id = it.titleRes) } ?: stringResource(id = R.string.app_name)

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = true,
        drawerContent = {
            ModalDrawerSheet(
                // Zera os insets para que o Header laranja suba até o limite da tela (status bar)
                windowInsets = WindowInsets(0.dp),
                modifier = Modifier.width(300.dp)
            ) {
                DrawerHeader()
                Spacer(modifier = Modifier.height(8.dp))
                AppRoutes.entries.forEach { route ->
                    NavigationDrawerItem(
                        label = { Text(stringResource(id = route.titleRes)) },
                        selected = selectedRoute == route,
                        onClick = {
                            selectedRoute = route
                            scope.launch { drawerState.close() }
                        },
                        icon = { Icon(imageVector = route.icon, contentDescription = null) },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }
            }
        }
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            // Em tablets, quando o Drawer estiver FECHADO, exibimos o NavigationRail compacto.
            // Quando o Drawer ABRIR, o NavigationRail oculta suavemente evitando duplicidade.
            if (isTablet) {
                    NavigationRail(
                        header = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(
                                    imageVector = Icons.Default.Menu,
                                    contentDescription = stringResource(id = R.string.navigation_drawer_open)
                                )
                            }
                        }
                    ) {
                        Spacer(modifier = Modifier.height(8.dp))
                        AppRoutes.entries.forEach { route ->
                            NavigationRailItem(
                                selected = selectedRoute == route,
                                onClick = { selectedRoute = route },
                                icon = { Icon(imageVector = route.icon, contentDescription = null) },
                                alwaysShowLabel = false
                            )
                        }
                    }
            }

            // Área do Conteúdo Principal com TopAppBar
            Scaffold(
                modifier = Modifier.systemBarsPadding(),
                topBar = {
                    if (!isDetailScreen || isTablet) {
                        TopAppBar(
                            title = { Text(title) },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            navigationIcon = {
                                if (!isTablet) {
                                    IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                        Icon(
                                            imageVector = Icons.Default.Menu,
                                            contentDescription = stringResource(id = R.string.navigation_drawer_open)
                                        )
                                    }
                                }
                            }
                        )
                    }
                }
            ) { padding ->
                Box(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                ) {
                    SelectedScreen(selectedRoute, isTablet, scope, drawerState) { isDetailScreen = it }
                }
            }
        }
    }
}

/**
 * Header do Painel Lateral com fundo preenchendo até o topo da tela.
 */
@Composable
fun DrawerHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .statusBarsPadding() // Garante padding adequado para os ícones da barra de status
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher),
            contentDescription = null,
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(id = R.string.app_name),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(id = R.string.navegar),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Composable
fun SelectedScreen(
    route: AppRoutes?,
    isTablet: Boolean,
    scope: CoroutineScope,
    drawerState: DrawerState,
    onDetailChange: (Boolean) -> Unit
) {
    LaunchedEffect(route) {
        onDetailChange(route == AppRoutes.PESQUISA || route == AppRoutes.CLASSES)
    }

    when (route) {
        null -> InicioScreen()
        AppRoutes.ROTULOS -> RotulosProdutosScreen(isTablet)
        AppRoutes.CLASSES -> ClassesDeRiscoScreen(onMenuClick = { scope.launch { drawerState.open() } })
        AppRoutes.NUMERO_RISCO -> NumeroRiscoScreen()
        AppRoutes.PESQUISA -> ProdutoListDetailScaffold(onMenuClick = { scope.launch { drawerState.open() } })
        AppRoutes.INFRACOES -> InfracoesScreen()
        AppRoutes.TELEFONES -> TelefonesUteisScreen()
        AppRoutes.SOBRE -> SobreAppScreen()
    }
}