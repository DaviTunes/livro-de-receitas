package com.example.prova_parcial_mobile.viewmodel

import com.example.prova_parcial_mobile.model.Receita

/** Todos os estados da operação assíncrona. */
sealed interface ReceitasUiState {
    data object Carregando : ReceitasUiState
    data object Erro : ReceitasUiState
    data object Vazio : ReceitasUiState
    data class Sucesso(val receitas: List<Receita>) : ReceitasUiState
}
