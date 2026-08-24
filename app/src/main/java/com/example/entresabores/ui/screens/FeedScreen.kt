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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.entresabores.data.articleList
import com.example.entresabores.model.Article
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

    FeedContent(
        visibleArticles = visibleArticles,
        searchQuery = searchQuery,
        onSearchQueryChange = { searchQuery = it },
        showShortReadsOnly = showShortReadsOnly,
        onShortReadsOnlyChange = { showShortReadsOnly = it },
        selectedTab = selectedTab,
        onTabSelected = { selectedTab = it },
        applauseCount = applauseCount,
        onApplaud = { applauseCount++ },
        modifier = modifier
    )
}

@Composable
fun FeedContent(
    visibleArticles: List<Article>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showShortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
) {
    val resultCount = visibleArticles.size

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        BarraSuperior()

        Pestanas(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected
        )

        Separador()

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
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
                    onCheckedChange = onShortReadsOnlyChange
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
            onClick = onApplaud,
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

@Preview(showBackground = true, name = "Feed con resultados")
@Composable
fun FeedContentWithResultsPreview() {
    EntreSaboresTheme {
        FeedContent(
            visibleArticles = articleList,
            searchQuery = "pasta",
            onSearchQueryChange = {},
            showShortReadsOnly = false,
            onShortReadsOnlyChange = {},
            selectedTab = "Para ti",
            onTabSelected = {},
            applauseCount = 3,
            onApplaud = {}
        )
    }
}

@Preview(showBackground = true, name = "Feed sin resultados")
@Composable
fun FeedContentEmptyPreview() {
    EntreSaboresTheme {
        FeedContent(
            visibleArticles = emptyList(),
            searchQuery = "sin coincidencias",
            onSearchQueryChange = {},
            showShortReadsOnly = false,
            onShortReadsOnlyChange = {},
            selectedTab = "Para ti",
            onTabSelected = {},
            applauseCount = 0,
            onApplaud = {}
        )
    }
}