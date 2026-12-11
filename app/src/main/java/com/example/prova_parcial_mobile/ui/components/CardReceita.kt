package com.example.prova_parcial_mobile.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.prova_parcial_mobile.R
import com.example.prova_parcial_mobile.model.Receita
import com.example.prova_parcial_mobile.model.imagemRes

@Composable
fun CardReceita(receita: Receita, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // imagemRes é Int?: só desenha a imagem quando existe
            receita.imagemRes?.let { res ->
                Image(
                    painter = painterResource(res),
                    contentDescription = stringResource(R.string.imagem_receita),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(MaterialTheme.shapes.medium)
                )
            }
            Text(
                text = receita.nome,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 12.dp)
            )
            Text(stringResource(R.string.tempo_preparo, receita.tempoFormatado))
            Text(stringResource(R.string.qtd_ingredientes, receita.ingredientes.size))
            if (receita.concluida) {
                Text(
                    text = stringResource(R.string.selo_concluida),
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
