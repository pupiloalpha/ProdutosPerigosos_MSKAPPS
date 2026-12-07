// Arquivo: telas/listas/DetalheSubClasseScreen.kt
package com.msk.produtosperigosos.telas.listas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.msk.produtosperigosos.R
import com.msk.produtosperigosos.telas.viewmodel.DetalheSubClasseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalheSubClasseScreen(
    classeIndex: Int,
    onBack: (() -> Unit)? = null,
    viewModel: DetalheSubClasseViewModel = viewModel()
) {
    val classe by viewModel.classe.collectAsState()
    val subclasses by viewModel.subclasses.collectAsState()

    LaunchedEffect(classeIndex) {
        viewModel.loadData(classeIndex + 1)
    }

    val rotulosClasse = remember {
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

    fun getRotulos(i: Int): IntArray {
        return when (i) {
            0 -> intArrayOf(R.drawable.rotulo_explosivo, R.drawable.rotulo_explosivo, R.drawable.rotulo_explosivo, R.drawable.rotulo_explosivo_4, R.drawable.rotulo_explosivo_5, R.drawable.rotulo_explosivo_6)
            1 -> intArrayOf(R.drawable.rotulo_gas_inflamavel, R.drawable.rotulo_gas_nao_toxico, R.drawable.rotulo_gas_toxico)
            2 -> intArrayOf(R.drawable.rotulo_liquido_inflamavel)
            3 -> intArrayOf(R.drawable.rotulo_solido_inflamavel, R.drawable.rotulo_combustao_expontanea, R.drawable.rotulo_perigoso_quando_molhado)
            4 -> intArrayOf(R.drawable.rotulo_oxidante, R.drawable.rotulo_peroxido_organico)
            5 -> intArrayOf(R.drawable.rotulo_toxico, R.drawable.rotulo_nocivo, R.drawable.rotulo_substancia_infectante)
            6 -> intArrayOf(R.drawable.rotulo_radioativo_veic, R.drawable.rotulo_fissil)
            7 -> intArrayOf(R.drawable.rotulo_corrosivo)
            8 -> intArrayOf(R.drawable.rotulo_substancias_diversas)
            else -> intArrayOf()
        }
    }

    Scaffold(
        topBar = {
            if (onBack != null) {
                TopAppBar(
                    title = { Text(stringResource(R.string.dica_detalhe_classe)) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onSurface
                    )
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
        ) {
            // Cartão do Cabeçalho da Classe de Risco
            classe?.let { c ->
                item {
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = c.titulo_curto,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            Image(
                                painter = painterResource(id = rotulosClasse.getOrElse(classeIndex) { R.drawable.rotulo_substancias_diversas }),
                                contentDescription = "Rótulo da Classe",
                                modifier = Modifier.size(110.dp)
                            )

                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = c.descricao,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Subclasses Acompanhadas",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }

            // Lista de Subclasses em Cards
            if (subclasses.isNotEmpty()) {
                val rotulosDaClasse = getRotulos(classeIndex)
                itemsIndexed(subclasses) { index, sub ->
                    OutlinedCard(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (index < rotulosDaClasse.size) {
                                Image(
                                    painter = painterResource(id = rotulosDaClasse[index]),
                                    contentDescription = "Rótulo da Subclasse",
                                    modifier = Modifier.size(56.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = sub.nome,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = sub.descricao,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            } else if (classeIndex == 6) { // Tratamento Especial para Classe 7
                item {
                    OutlinedCard(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.rotulo_fissil),
                                contentDescription = "Rótulo Físsil",
                                modifier = Modifier.size(56.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Produtos Físseis",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Emissão de radiação ionizante",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                                Text(
                                    text = "Substâncias e artefatos sujeitos a fissão nuclear.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            } else {
                item {
                    Text(
                        text = stringResource(R.string.sem_subclasse),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
        }
    }
}