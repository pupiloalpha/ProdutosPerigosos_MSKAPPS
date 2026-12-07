// Arquivo: telas/RotulosProdutosScreen.kt
package com.msk.produtosperigosos.telas

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.msk.produtosperigosos.R
import com.msk.produtosperigosos.ui.getGridCellsCount

@Composable
fun RotulosProdutosScreen(isTablet: Boolean = false) {
    val scrollState = rememberScrollState()

    val containerWidth = if (isTablet) 1200.dp else 800.dp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = containerWidth),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = stringResource(R.string.rotulos_banner_intro),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            val isTwoColumn = isTablet

            if (isTwoColumn) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        SecaoPainelSeguranca()
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        SecaoRotulosRisco()
                    }
                }
            } else {
                SecaoPainelSeguranca()
                SecaoRotulosRisco()
            }

            SectionHeader(stringResource(R.string.rotulos_secao3), Icons.Default.Info)

            val gridCells = getGridCellsCount()
            if (gridCells > 1) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SubCardSinalizacao(
                        modifier = Modifier.weight(1f),
                        imageRes = R.drawable.transporte_um_produto,
                        title = stringResource(R.string.rotulos_produto_unico),
                        description = stringResource(R.string.rotulos_produto_unico_desc)
                    )

                    SubCardSinalizacao(
                        modifier = Modifier.weight(1f),
                        imageRes = R.drawable.transporte_dois_produtos,
                        title = stringResource(R.string.rotulos_carga_fracionada),
                        description = stringResource(R.string.rotulos_carga_fracionada_desc)
                    )
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SubCardSinalizacao(
                        imageRes = R.drawable.transporte_um_produto,
                        title = stringResource(R.string.rotulos_produto_unico),
                        description = stringResource(R.string.rotulos_produto_unico_desc)
                    )

                    SubCardSinalizacao(
                        imageRes = R.drawable.transporte_dois_produtos,
                        title = stringResource(R.string.rotulos_carga_fracionada),
                        description = stringResource(R.string.rotulos_carga_fracionada_desc)
                    )
                }
            }

            SectionHeader(
                title = stringResource(R.string.rotulos_secao4),
                icon = Icons.Default.Info
            )

            if (isTwoColumn) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Box(Modifier.weight(1f)) { ExpandableSinalizacaoCard(stringResource(R.string.rotulos_temp_elevada), R.drawable.rotulo_temperatura, null, stringResource(R.string.rotulos_temp_elevada_desc), "") }
                        Box(Modifier.weight(1f)) { ExpandableSinalizacaoCard(stringResource(R.string.rotulos_poluente), R.drawable.rotulo_meioambiente, null, stringResource(R.string.rotulos_poluente_desc), "") }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Box(Modifier.weight(1f)) { ExpandableSinalizacaoCard(stringResource(R.string.rotulos_animais_pereciveis), R.drawable.rotulo_animal_vivo, R.drawable.perecivel, stringResource(R.string.rotulos_animais_pereciveis_desc), "Perecíveis") }
                        Box(Modifier.weight(1f)) { ExpandableSinalizacaoCard(stringResource(R.string.rotulos_modais), R.drawable.rotulo_ferroviario, R.drawable.rotulo_maritimo, stringResource(R.string.rotulos_modais_desc), "Marítimo") }
                    }
                    ExpandableSinalizacaoCard(stringResource(R.string.rotulos_magneticos), R.drawable.rotulo_magnetizante, null, stringResource(R.string.rotulos_magneticos_desc), "")
                }
            } else {
                ExpandableSinalizacaoCard(stringResource(R.string.rotulos_temp_elevada), R.drawable.rotulo_temperatura, null, stringResource(R.string.rotulos_temp_elevada_desc), "")
                ExpandableSinalizacaoCard(stringResource(R.string.rotulos_poluente), R.drawable.rotulo_meioambiente, null, stringResource(R.string.rotulos_poluente_desc), "")
                ExpandableSinalizacaoCard(stringResource(R.string.rotulos_animais_pereciveis), R.drawable.rotulo_animal_vivo, R.drawable.perecivel, stringResource(R.string.rotulos_animais_pereciveis_desc), "Perecíveis")
                ExpandableSinalizacaoCard(stringResource(R.string.rotulos_modais), R.drawable.rotulo_ferroviario, R.drawable.rotulo_maritimo, stringResource(R.string.rotulos_modais_desc), "Marítimo")
                ExpandableSinalizacaoCard(stringResource(R.string.rotulos_magneticos), R.drawable.rotulo_magnetizante, null, stringResource(R.string.rotulos_magneticos_desc), "")
            }
        }
    }
}

@Composable
fun SecaoPainelSeguranca() {
    SectionHeader(stringResource(R.string.rotulos_secao1), Icons.Default.Warning)
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(stringResource(R.string.rotulos_descricao_painel), style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(12.dp))
            Image(painter = painterResource(id = R.drawable.painel), contentDescription = null, modifier = Modifier.fillMaxWidth().height(180.dp), contentScale = ContentScale.Fit)
            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(12.dp))
            InfoBulletPoint(stringResource(R.string.rotulos_numero_risco_titulo), stringResource(R.string.rotulos_numero_risco_desc))
            Spacer(modifier = Modifier.height(8.dp))
            InfoBulletPoint(stringResource(R.string.rotulos_numero_onu_titulo), stringResource(R.string.rotulos_numero_onu_desc))
        }
    }
}

@Composable
fun SecaoRotulosRisco() {
    SectionHeader(stringResource(R.string.rotulos_secao2), Icons.Default.Warning)
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(stringResource(R.string.rotulos_rotulo_risco_descricao), style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(12.dp))
            Image(painter = painterResource(id = R.drawable.rotulo_combustao_expontanea), contentDescription = null, modifier = Modifier.fillMaxWidth().height(180.dp), contentScale = ContentScale.Fit)
            Spacer(modifier = Modifier.height(12.dp))
            InfoBulletPoint(stringResource(R.string.rotulos_metade_superior_titulo), stringResource(R.string.rotulos_metade_superior_desc))
            Spacer(modifier = Modifier.height(6.dp))
            InfoBulletPoint(stringResource(R.string.rotulos_metade_inferior_titulo), stringResource(R.string.rotulos_metade_inferior_desc))
        }
    }
}

@Composable
fun SectionHeader(title: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 8.dp)) {
        Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
fun InfoBulletPoint(title: String, description: String) {
    Column {
        Text(text = title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
        Text(text = description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun SubCardSinalizacao(modifier: Modifier = Modifier, imageRes: Int, title: String, description: String) {
    OutlinedCard(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Image(painter = painterResource(id = imageRes), contentDescription = title, modifier = Modifier.fillMaxWidth().height(110.dp), contentScale = ContentScale.Fit)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun ExpandableSinalizacaoCard(title: String, imageRes: Int, secondaryImageRes: Int? = null, description: String, secondaryDescription: String) {
    var expanded by remember { mutableStateOf(false) }
    OutlinedCard(onClick = { expanded = !expanded }, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(text = title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                Icon(imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null)
            }
            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.fillMaxWidth().padding(top = 12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Image(painter = painterResource(id = imageRes), contentDescription = null, modifier = Modifier.height(90.dp).weight(1f), contentScale = ContentScale.Fit)
                        if (secondaryImageRes != null) {
                            Image(painter = painterResource(id = secondaryImageRes), contentDescription = null, modifier = Modifier.height(90.dp).weight(1f), contentScale = ContentScale.Fit)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Text(text = description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Start)
                        if (secondaryImageRes != null) {
                            Text(text = secondaryDescription, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Start)
                        }
                    }
                }
            }
        }
    }
}