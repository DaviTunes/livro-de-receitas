package com.example.prova_parcial_mobile.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.prova_parcial_mobile.R
import com.example.prova_parcial_mobile.ui.components.CardReceita
import com.example.prova_parcial_mobile.ui.components.TelaCarregando
import com.example.prova_parcial_mobile.ui.components.TelaErro
import com.example.prova_parcial_mobile.ui.components.TelaVazia
import com.example.prova_parcial_mobile.viewmodel.ReceitasUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConcluidasScreen(
    estado: ReceitasUiState,
    onReceitaClick: (String) -> Unit,
    onVoltar: () -> Unit,
    onTentarNovamente: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.concluidas)) },
                navigationIcon = {
                    TextButton(onClick = onVoltar) { Text(stringResource(R.string.voltar)) }
                }
            )
        }
    ) { padding ->
        val modifier = Modifier.padding(padding)
        when (estado) {
            ReceitasUiState.Carregando -> TelaCarregando(modifier)
            ReceitasUiState.Erro -> TelaErro(onTentarNovamente, modifier)
            ReceitasUiState.Vazio -> TelaVazia(stringResource(R.string.lista_vazia), modifier)
            is ReceitasUiState.Sucesso -> {
                val concluidas = estado.receitas.filter { it.concluida }
                if (concluidas.isEmpty()) {
                    // Lista vazia: nenhuma receita marcada como concluída ainda
                    TelaVazia(stringResource(R.string.nenhuma_concluida), modifier)
                } else {
                    LazyColumn(
                        modifier = modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(concluidas, key = { it.id }) { receita ->
                            CardReceita(receita, onClick = { onReceitaClick(receita.id) })
                        }
                    }
                }
            }
        }
    }
}
