// Arquivo: telas/listas/NumeroRiscoScreen.kt
package com.msk.produtosperigosos.telas.listas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Dangerous
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.msk.produtosperigosos.AppProdutosPerigosos
import com.msk.produtosperigosos.db.Risco
import com.msk.produtosperigosos.ui.getGridCellsCount

@Composable
fun NumeroRiscoScreen() {
    val context = LocalContext.current
    val app = context.applicationContext as AppProdutosPerigosos
    val dao = app.produtoPerigosoDao

    var riscos by remember { mutableStateOf<List<Risco>>(emptyList()) }
    var query by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        riscos = dao.buscarTodosRiscos()
    }

    val filteredItems by remember(query, riscos) {
        derivedStateOf {
            if (query.isEmpty()) {
                riscos
            } else {
                riscos.filter {
                    it.codigo.contains(query, ignoreCase = true) ||
                            it.titulo.contains(query, ignoreCase = true)
                }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Pesquisar Código ou Título") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) {
                        Icon(Icons.Default.Clear, contentDescription = "Limpar busca")
                    }
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(getGridCellsCount()),
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(filteredItems, key = { it.codigo }) { risco ->
                RiscoCard(risco = risco)
            }
        }
    }
}

@Composable
fun RiscoCard(risco: Risco) {
    val isProibidoAgua = risco.codigo.startsWith("X", ignoreCase = true)
    val isReageAgua = risco.reacao_agua

    val containerColor = when {
        isProibidoAgua -> MaterialTheme.colorScheme.errorContainer
        isReageAgua -> MaterialTheme.colorScheme.tertiaryContainer
        else -> MaterialTheme.colorScheme.surfaceContainerHigh
    }

    val contentColor = when {
        isProibidoAgua -> MaterialTheme.colorScheme.onErrorContainer
        isReageAgua -> MaterialTheme.colorScheme.onTertiaryContainer
        else -> MaterialTheme.colorScheme.onSurface
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (isProibidoAgua || isReageAgua) {
                    Icon(
                        imageVector = if (isProibidoAgua) Icons.Default.Dangerous else Icons.Default.Warning,
                        contentDescription = null,
                        modifier = Modifier.padding(end = 8.dp),
                        tint = contentColor
                    )
                }
                Text(
                    text = "Código: ${risco.codigo}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = risco.titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = contentColor
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = risco.descricao,
                style = MaterialTheme.typography.bodyMedium,
                color = contentColor
            )

            if (isProibidoAgua || isReageAgua) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
                    shape = MaterialTheme.shapes.extraSmall
                ) {
                    Text(
                        text = if (isProibidoAgua) "PROIBIDO USAR ÁGUA! REAÇÃO VIOLENTA" else "CUIDADO! REAGE COM ÁGUA",
                        style = MaterialTheme.typography.labelMedium,
                        color = contentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}