// Arquivo: telas/ProdutoDetailScreen.kt
package com.msk.produtosperigosos.telas

import android.graphics.Typeface
import android.text.style.StyleSpan
import android.text.style.UnderlineSpan
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.core.text.HtmlCompat
import com.msk.produtosperigosos.R
import com.msk.produtosperigosos.telas.viewmodel.ProdutoDetailViewModel

/**
 * Tela de detalhes de um produto perigoso.
 * 
 * Exibe as informações detalhadas de um produto, incluindo seu rótulo de risco,
 * nome, número ONU e outras especificações relevantes.
 *
 * @param viewModel ViewModel contendo o estado da tela de detalhes do produto.
 * @param onBack Callback opcional para lidar com o evento de voltar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProdutoDetailScreen(viewModel: ProdutoDetailViewModel, onBack: (() -> Unit)? = null) {
    val scrollState = rememberScrollState()
    val uiState by viewModel.uiState.collectAsState()

    if (uiState == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val data = uiState!!
    val produto = data.produto

    val rotuloId = remember(produto.classeRisco) {
        when (produto.classeRisco) {
            "1.1", "1.2", "1.3" -> R.drawable.rotulo_explosivo
            "1.4" -> R.drawable.rotulo_explosivo_4
            "1.5" -> R.drawable.rotulo_explosivo_5
            "1.6" -> R.drawable.rotulo_explosivo_6
            "2.1" -> R.drawable.rotulo_gas_inflamavel
            "2.2" -> R.drawable.rotulo_gas_nao_toxico
            "2.3" -> R.drawable.rotulo_gas_toxico
            "3" -> R.drawable.rotulo_liquido_inflamavel
            "4.1" -> R.drawable.rotulo_solido_inflamavel
            "4.2" -> R.drawable.rotulo_combustao_expontanea
            "4.3" -> R.drawable.rotulo_perigoso_quando_molhado
            "5.1" -> R.drawable.rotulo_oxidante
            "5.2" -> R.drawable.rotulo_peroxido_organico
            "6.1" -> R.drawable.rotulo_toxico
            "6.2" -> R.drawable.rotulo_substancia_infectante
            "7" -> R.drawable.rotulo_radioativo_veic
            "8" -> R.drawable.rotulo_corrosivo
            "9" -> R.drawable.rotulo_substancias_diversas
            else -> R.drawable.rotulo_explosivo
        }
    }

    Scaffold(
        topBar = {
            if (onBack != null) {
                TopAppBar(
                    title = { Text(stringResource(R.string.dica_produto)) },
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
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Cartão de Identificação do Produto (ONU e Rótulo)
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "ONU ${produto.numeroONU}",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = produto.descricao,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = rotuloId),
                            contentDescription = "Rótulo de Risco",
                            modifier = Modifier.size(90.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            data.classe?.let { classe ->
                                Text(
                                    text = classe.titulo_curto,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            data.subclasse?.let { sub ->
                                Text(
                                    text = "Subclasse: ${sub.codigo}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = sub.nome,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                    data.risco?.let { risco ->
                        if (risco.reacao_agua.equals(false)) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Número de Risco: ${produto.numeroRisco}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = risco.titulo,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }

            // Alerta de Reatividade
            data.risco?.let { risco ->
                if (risco.reacao_agua) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "ATENÇÃO: PERIGO COM ÁGUA",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Número de Risco: ${produto.numeroRisco}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = risco.titulo,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            data.reageAgua?.let { reage ->
                                Text(text = "Produtos de Reação", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                InfoItem(title = "Gás Tóxico Gerado", content = "${reage.gasToxicoCodigo} - ${reage.gasToxicoDescricao}")
                            }
                        }
                    }
                }
            }

            // Guia de Emergência
            data.guia?.let { guia ->
                OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Guia ${guia.numeroGuia}: ${guia.nome}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                        InfoItem(title = "Risco à Saúde", content = guia.riscoSaude)
                        InfoItem(title = "Risco de Incêndio", content = guia.riscoIncendio)
                        InfoItem(title = "Proteção (EPI)", content = guia.epi)
                        InfoItem(title = "Isolamento", content = guia.isolamento)
                        InfoItem(title = "Evacuação", content = guia.evacuacao)
                    }
                }
            }

            // Distâncias de Isolamento
            data.distancia?.let { dist ->
                OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Distâncias de Isolamento",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                        InfoItem(
                            title = "Pequeno Derrame",
                            content = "Derramamento de uma embalagem pequena ou de uma fuga pequena de uma embalagem grande<br/>"+
                                    "- ISOLAR em todas as direções: ${dist.derramePequenoIsolar}m<br/>" +
                                    "- PROTEGER as pessoas a sotavento (<b>a favor do vento</b>): " +
                                    "Dia: ${dist.derramePequenoProtegerDia}km | Noite: ${dist.derramePequenoProtegerNoite}km"
                        )
                        InfoItem(
                            title = "Grande Derrame",
                            content = "Derramamento de uma embalagem grande ou de muitas embalagens pequenas<br/>"+
                                    "- ISOLAR em todas as direções: ${dist.derrameGrandeIsolar}m<br/>" +
                                    "- PROTEGER as pessoas a sotavento (<b>a favor do vento</b>): " +
                                    "Dia: ${dist.derrameGrandeProtegerDia}km | Noite: ${dist.derrameGrandeProtegerNoite}km"
                        )
                    }
                }
            }
        }
    }
}

/**
 * Componente que exibe um item informativo de título e conteúdo.
 *
 * @param title Título ou rótulo do item.
 * @param content Conteúdo ou valor associado ao título.
 */
@Composable
fun InfoItem(title: String, content: String) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.secondary
        )
        Text(
            text = formatHtmlToAnnotatedString(content),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
/**
 * Formata uma string contendo tags HTML em um [AnnotatedString] estilizado para o Compose.
 *
 * Converte tags básicas de HTML (como negrito e sublinhado) em estilos aplicados ao texto.
 *
 * @param html String contendo o conteúdo formatado em HTML.
 * @return Um [AnnotatedString] formatado.
 */
fun formatHtmlToAnnotatedString(html: String): AnnotatedString {
    return buildAnnotatedString {
        val spanned = HtmlCompat.fromHtml(html, HtmlCompat.FROM_HTML_MODE_LEGACY)
        append(spanned.toString())

        spanned.getSpans(0, spanned.length, Any::class.java).forEach { span ->
            val start = spanned.getSpanStart(span)
            val end = spanned.getSpanEnd(span)
            when (span) {
                is StyleSpan -> if (span.style == Typeface.BOLD) addStyle(SpanStyle(fontWeight = FontWeight.Bold), start, end)
                is UnderlineSpan -> addStyle(SpanStyle(textDecoration = TextDecoration.Underline), start, end)
            }
        }
    }
}