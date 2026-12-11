package com.example.prova_parcial_mobile.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.prova_parcial_mobile.data.ReceitasRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ReceitasViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ReceitasRepository(application.assets)

    private val _uiState = MutableStateFlow<ReceitasUiState>(ReceitasUiState.Carregando)
    val uiState: StateFlow<ReceitasUiState> = _uiState.asStateFlow()

    private var jobCarregamento: Job? = null

    init {
        carregar()
    }

    /** Também usada pelo botão "Tentar novamente". Ignora chamadas enquanto já está carregando. */
    fun carregar() {
        if (jobCarregamento?.isActive == true) return
        _uiState.value = ReceitasUiState.Carregando
        jobCarregamento = viewModelScope.launch {
            _uiState.value = try {
                val receitas = repository.carregarReceitas()
                if (receitas.isEmpty()) ReceitasUiState.Vazio else ReceitasUiState.Sucesso(receitas)
            } catch (e: CancellationException) {
                throw e // nunca engolir cancelamento de corrotina
            } catch (e: Exception) {
                ReceitasUiState.Erro // sem logar conteúdo: nada sensível sai no Logcat
            }
        }
    }

    fun alternarConcluida(id: String, concluida: Boolean) {
        _uiState.update { estado ->
            if (estado is ReceitasUiState.Sucesso) {
                estado.copy(receitas = estado.receitas.map {
                    if (it.id == id) it.copy(concluida = concluida) else it
                })
            } else estado
        }
    }
}
