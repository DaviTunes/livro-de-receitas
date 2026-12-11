package com.example.prova_parcial_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.prova_parcial_mobile.navigation.AppRoute
import com.example.prova_parcial_mobile.ui.screens.ConcluidasScreen
import com.example.prova_parcial_mobile.ui.screens.DetalheReceitaScreen
import com.example.prova_parcial_mobile.ui.screens.ListaReceitasScreen
import com.example.prova_parcial_mobile.ui.theme.LivroDeReceitasTheme
import com.example.prova_parcial_mobile.viewmodel.NavegacaoViewModel
import com.example.prova_parcial_mobile.viewmodel.ReceitasViewModel

// Activity única: todas as telas são composables e a navegação usa Navigation 3.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LivroDeReceitasTheme {
                AppNavegacao()
            }
        }
    }
}

@Composable
private fun AppNavegacao(
    receitasViewModel: ReceitasViewModel = viewModel(),
    navegacaoViewModel: NavegacaoViewModel = viewModel()
) {
    val estado by receitasViewModel.uiState.collectAsStateWithLifecycle()

    NavDisplay(
        backStack = navegacaoViewModel.pilha,
        onBack = navegacaoViewModel::voltar,
        entryProvider = { rota ->
            when (rota) {
                AppRoute.Lista -> NavEntry(rota) {
                    ListaReceitasScreen(
                        estado = estado,
                        onReceitaClick = { navegacaoViewModel.navegarPara(AppRoute.Detalhe(it)) },
                        onConcluidasClick = { navegacaoViewModel.navegarPara(AppRoute.Concluidas) },
                        onTentarNovamente = receitasViewModel::carregar
                    )
                }

                is AppRoute.Detalhe -> NavEntry(rota) {
                    DetalheReceitaScreen(
                        estado = estado,
                        receitaId = rota.receitaId,
                        onConcluidaChange = receitasViewModel::alternarConcluida,
                        onVoltar = navegacaoViewModel::voltar,
                        onTentarNovamente = receitasViewModel::carregar
                    )
                }

                AppRoute.Concluidas -> NavEntry(rota) {
                    ConcluidasScreen(
                        estado = estado,
                        onReceitaClick = { navegacaoViewModel.navegarPara(AppRoute.Detalhe(it)) },
                        onVoltar = navegacaoViewModel::voltar,
                        onTentarNovamente = receitasViewModel::carregar
                    )
                }
            }
        }
    )
}
