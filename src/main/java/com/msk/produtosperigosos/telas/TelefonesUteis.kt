package com.msk.produtosperigosos.telas

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Modelo de dados para representar um telefone de emergência/órgão útil.
 */
data class TelefoneUtilItem(
    val id: String,
    val nomeOrgao: String,
    val numeroTelefone: String,
    val descricaoNumero: String,
    val eEmergenciaDireta: Boolean = false
)

@Composable
fun TelefonesUteisScreen() {
    val context = LocalContext.current

    fun dialNumber(number: String) {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$number")
        }
        context.startActivity(intent)
    }

    // Lista de telefones com dados estruturados
    val listaTelefones = listOf(
        TelefoneUtilItem("bombeiros", "Corpo de Bombeiros Militar", "193", "Emergências, Incêndios e Resgate", eEmergenciaDireta = true),
        TelefoneUtilItem("samu", "SAMU", "192", "Atendimento Móvel de Urgência", eEmergenciaDireta = true),
        TelefoneUtilItem("sedec", "Defesa Civil", "199", "Alertas e Desastres Locais", eEmergenciaDireta = true),
        TelefoneUtilItem("prf", "Polícia Rodoviária Federal", "191", "Ocorrências em Rodovias Federais"),
        TelefoneUtilItem("policia", "Polícia Militar", "190", "Policiamento e Ordem Pública"),
        TelefoneUtilItem("cenad", "CENAD", "0800 644 0199", "Gerenciamento de Riscos e Desastres"),
        TelefoneUtilItem("antt", "ANTT", "166", "Fiscalização de Transporte Terrestre")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 300.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(listaTelefones, key = { it.id }) { item ->
                TelefoneCardItem(
                    item = item,
                    onDialClick = { dialNumber(item.numeroTelefone.replace(" ", "")) }
                )
            }
        }
    }
}

/**
 * Componente unificado de Card para Ação de Ligação Direta.
 */
@Composable
fun TelefoneCardItem(
    item: TelefoneUtilItem,
    onDialClick: () -> Unit
) {
    // Definição de cores do ícone e do texto conforme a natureza do serviço (emergência vs institucional)
    val iconContainerColor = if (item.eEmergenciaDireta) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primaryContainer
    val iconContentColor = if (item.eEmergenciaDireta) MaterialTheme.colorScheme.onError else MaterialTheme.colorScheme.onPrimaryContainer
    val numberTextColor = if (item.eEmergenciaDireta) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary

    OutlinedCard(
        onClick = onDialClick,
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = item.nomeOrgao,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = item.descricaoNumero,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.numeroTelefone,
                    style = if (item.eEmergenciaDireta) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = numberTextColor
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Botão de ícone do telefone com estilo/cor de acordo com a prioridade
            FilledTonalIconButton(
                onClick = onDialClick,
                colors = IconButtonDefaults.filledTonalIconButtonColors(
                    containerColor = iconContainerColor,
                    contentColor = iconContentColor
                ),
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = "Ligar para ${item.nomeOrgao}"
                )
            }
        }
    }
}