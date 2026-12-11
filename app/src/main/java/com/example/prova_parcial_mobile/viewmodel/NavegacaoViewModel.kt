package com.example.prova_parcial_mobile.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.prova_parcial_mobile.navigation.AppRoute

/** Guarda a pilha de telas no ViewModel: sobrevive à rotação. */
class NavegacaoViewModel : ViewModel() {
    val pilha = mutableStateListOf<AppRoute>(AppRoute.Lista)

    fun navegarPara(rota: AppRoute) {
        pilha.add(rota)
    }

    fun voltar() {
        if (pilha.size > 1) pilha.removeAt(pilha.lastIndex)
    }
}
