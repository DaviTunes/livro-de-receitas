package com.example.prova_parcial_mobile.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LaranjaReceita = Color(0xFFB4531F)
private val LaranjaClaro = Color(0xFFFFB68A)
private val MarromEscuro = Color(0xFF4A1F00)

val CardFundoClaro = Color(0xFFFFF1E8)
val CardFundoEscuro = Color(0xFF2B211B)

private val Claro = lightColorScheme(
    primary = LaranjaReceita,
    onPrimary = Color.White,
    primaryContainer = CardFundoClaro,
    onPrimaryContainer = MarromEscuro
)

private val Escuro = darkColorScheme(
    primary = LaranjaClaro,
    onPrimary = MarromEscuro,
    primaryContainer = CardFundoEscuro,
    onPrimaryContainer = LaranjaClaro
)

@Composable
fun LivroDeReceitasTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) Escuro else Claro,
        content = content
    )
}
