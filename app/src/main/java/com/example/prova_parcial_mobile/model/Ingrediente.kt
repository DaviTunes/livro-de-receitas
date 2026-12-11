package com.example.prova_parcial_mobile.model

import kotlinx.serialization.Serializable

@Serializable
data class Ingrediente(
    val id: String,
    val nome: String,
    val quantidade: String
)
