package com.example.prova_parcial_mobile.data

import android.content.res.AssetManager
import com.example.prova_parcial_mobile.model.Receita
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

/** Lê as receitas de assets/receitas.json (operação assíncrona: I/O fora da thread principal). */
class ReceitasRepository(private val assets: AssetManager) {

    private val json = Json { ignoreUnknownKeys = true }

    suspend fun carregarReceitas(): List<Receita> = withContext(Dispatchers.IO) {
        // Latência simulada só para o estado "Carregando" ser visível (como numa chamada de rede).
        delay(LATENCIA_SIMULADA_MS)
        val texto = assets.open(ARQUIVO).bufferedReader().use { it.readText() }
        json.decodeFromString<List<Receita>>(texto) // desserialização
    }

    private companion object {
        const val ARQUIVO = "receitas.json"
        const val LATENCIA_SIMULADA_MS = 800L // pode ser removida
    }
}
