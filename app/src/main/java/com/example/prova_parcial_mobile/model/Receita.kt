package com.example.prova_parcial_mobile.model

import kotlinx.serialization.Serializable

// @Serializable: o kotlinx.serialization converte o JSON de assets/receitas.json nesta classe.
@Serializable
data class Receita(
    val id: String,
    val nome: String,
    val tempoPreparoMinutos: Int,
    val ingredientes: List<Ingrediente>,
    val modoPreparo: List<String>,
    val concluida: Boolean = false,
    // Opcionais (String?): nem toda receita tem dica ou imagem própria
    val dica: String? = null,
    // Nome do drawable (ex.: "bolo_cenoura"). Ids de R.drawable não podem ser serializados.
    val imagem: String? = null
) {
    init {
        require(tempoPreparoMinutos > 0) { "tempoPreparoMinutos deve ser maior que 0" }
        require(ingredientes.isNotEmpty()) { "a receita precisa de pelo menos um ingrediente" }
    }

    // Ex.: 40 -> "40 min", 90 -> "1 h 30 min", 120 -> "2 h"
    val tempoFormatado: String
        get() {
            val horas = tempoPreparoMinutos / 60
            val minutos = tempoPreparoMinutos % 60
            return when {
                horas == 0 -> "$minutos min"
                minutos == 0 -> "$horas h"
                else -> "$horas h $minutos min"
            }
        }
}
