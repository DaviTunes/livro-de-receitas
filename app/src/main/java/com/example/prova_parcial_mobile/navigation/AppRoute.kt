package com.example.prova_parcial_mobile.navigation

sealed class AppRoute {
    data object Lista : AppRoute()
    data class Detalhe(val receitaId: String) : AppRoute()
    data object Concluidas : AppRoute()
}
