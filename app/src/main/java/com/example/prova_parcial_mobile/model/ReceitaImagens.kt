package com.example.prova_parcial_mobile.model

import androidx.annotation.DrawableRes
import com.example.prova_parcial_mobile.R

private val imagens: Map<String, Int> = mapOf(
    "bolo_cenoura" to R.drawable.bolo_cenoura,
    "brigadeiro" to R.drawable.brigadeiro,
    "omelete" to R.drawable.omelete,
    "pao_de_queijo" to R.drawable.pao_de_queijo,
    "pudim_leite" to R.drawable.pudim_leite,
    "strogonoff_frango" to R.drawable.strogonoff_frango
)

// Int? : null quando a receita não tem imagem ou o nome não existe no mapa
@get:DrawableRes
val Receita.imagemRes: Int?
    get() = imagem?.let { imagens[it] }
