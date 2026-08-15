/*
1. Al quitar el weight, la columna ya no ocupa solamente el espacio que queda
disponible y el contenido se acomoda diferente. Con weight(1f), la columna usa
el espacio sobrante y deja el espacio necesario para la miniatura.

2. El Modifier se recibe como parametro para que el componente pueda adaptarse
dependiendo de donde se use. Si dos pantallas necesitan espaciados diferentes,
se puede cambiar desde afuera sin modificar el componente.
*/
package com.example.entresabores.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.entresabores.data.articleList
import com.example.entresabores.ui.components.ArticuloItem
import com.example.entresabores.ui.components.BarraSuperior
import com.example.entresabores.ui.components.Pestanas
import com.example.entresabores.ui.components.Separador
import com.example.entresabores.ui.theme.EntreSaboresTheme

@Composable
fun FeedScreen(
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var showShortReadsOnly by rememberSaveable { mutableStateOf(false) }
    var selectedTab by rememberSaveable { mutableStateOf("Para ti") }

    // Prueba A: variable local ordinaria
    var applauseCount by rememberSaveable { mutableStateOf(0) }

    val visibleArticles = articleList.filter { article ->

        val matchesSearch =
            article.title.contains(searchQuery, ignoreCase = true) ||
                    article.author.contains(searchQuery, ignoreCase = true)

        val matchesShortReads =
            !showShortReadsOnly || article.readingMinutes <= 5

        val matchesTab = when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }

        matchesSearch && matchesShortReads && matchesTab
    }

    val resultCount = visibleArticles.size

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        BarraSuperior()

        Pestanas(
            selectedTab = selectedTab,
            onTabSelected = { selectedTab = it }
        )

        Separador()

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = {
                Text("Buscar por título o autor")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Switch(
                    checked = showShortReadsOnly,
                    onCheckedChange = {
                        showShortReadsOnly = it
                    }
                )

                Text(
                    text = "Solo lecturas cortas",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Text(
                text = if (resultCount == 1) {
                    "1 resultado"
                } else {
                    "$resultCount resultados"
                }
            )
        }

        TextButton(
            onClick = {
                applauseCount++
            },
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            Text("Aplaudir · $applauseCount")
        }

        Separador()

        if (visibleArticles.isEmpty()) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("No se encontraron artículos")
                Text("Cambia la pestaña, la búsqueda o el filtro.")
            }
        } else {
            visibleArticles.forEach { article ->
                ArticuloItem(article = article)
                Separador()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FeedScreenPreview() {
    EntreSaboresTheme {
        FeedScreen()
    }
}