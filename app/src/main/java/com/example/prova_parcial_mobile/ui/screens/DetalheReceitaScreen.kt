package com.example.prova_parcial_mobile.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.prova_parcial_mobile.R
import com.example.prova_parcial_mobile.model.Receita
import com.example.prova_parcial_mobile.model.imagemRes
import com.example.prova_parcial_mobile.ui.components.TelaCarregando
import com.example.prova_parcial_mobile.ui.components.TelaErro
import com.example.prova_parcial_mobile.ui.components.TelaVazia
import com.example.prova_parcial_mobile.viewmodel.ReceitasUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalheReceitaScreen(
    estado: ReceitasUiState,
    receitaId: String,
    onConcluidaChange: (String, Boolean) -> Unit,
    onVoltar: () -> Unit,
    onTentarNovamente: () -> Unit
) {
    // find devolve Receita?: tratamos o caso nulo (receita inexistente)
    val receita = (estado as? ReceitasUiState.Sucesso)?.receitas?.find { it.id == receitaId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(receita?.nome ?: stringResource(R.string.app_name)) },
                navigationIcon = {
                    TextButton(onClick = onVoltar) { Text(stringResource(R.string.voltar)) }
                }
            )
        }
    ) { padding ->
        val modifier = Modifier.padding(padding)
        when {
            estado is ReceitasUiState.Carregando -> TelaCarregando(modifier)
            estado is ReceitasUiState.Erro -> TelaErro(onTentarNovamente, modifier)
            receita == null -> TelaVazia(stringResource(R.string.receita_nao_encontrada), modifier)
            else -> ConteudoDetalhe(receita, onConcluidaChange, modifier)
        }
    }
}

@Composable
private fun ConteudoDetalhe(
    receita: Receita,
    onConcluidaChange: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        receita.imagemRes?.let { res ->
            item {
                Image(
                    painter = painterResource(res),
                    contentDescription = stringResource(R.string.imagem_receita),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(MaterialTheme.shapes.medium)
                )
            }
        }
        item { Text(stringResource(R.string.tempo_preparo, receita.tempoFormatado)) }

        item {
            Text(
                stringResource(R.string.titulo_ingredientes),
                style = MaterialTheme.typography.titleMedium
            )
        }
        items(receita.ingredientes, key = { it.id }) { ing ->
            Text("• ${ing.nome} — ${ing.quantidade}")
        }

        item {
            Text(
                stringResource(R.string.titulo_modo_preparo),
                style = MaterialTheme.typography.titleMedium
            )
        }
        items(receita.modoPreparo.size) { i ->
            Text(stringResource(R.string.passo_item, i + 1, receita.modoPreparo[i]))
        }

        // Dica é String?: o cartão só aparece quando existe
        receita.dica?.let { dica ->
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Text(
                        stringResource(R.string.titulo_dica),
                        style = MaterialTheme.typography.titleSmall,
                        modifier = Modifier.padding(start = 12.dp, top = 12.dp, end = 12.dp)
                    )
                    Text(dica, modifier = Modifier.padding(12.dp))
                }
            }
        }

        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(
                        value = receita.concluida,
                        role = Role.Checkbox,
                        onValueChange = { onConcluidaChange(receita.id, it) }
                    )
            ) {
                Checkbox(checked = receita.concluida, onCheckedChange = null)
                Text(stringResource(R.string.receita_concluida))
            }
        }
        item {
            Text(
                text = stringResource(
                    if (receita.concluida) R.string.status_concluida else R.string.status_pendente
                ),
                color = if (receita.concluida) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
