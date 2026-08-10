/*
1. Al quitar el weight, la columna ya no ocupa solamente el espacio que queda
disponible y el contenido se acomoda diferente. Con weight(1f), la columna usa
el espacio sobrante y deja el espacio necesario para la miniatura.

2. El Modifier se recibe como parametro para que el componente pueda adaptarse
dependiendo de donde se use. Si dos pantallas necesitan espaciados diferentes,
se puede cambiar desde afuera sin modificar el componente.
*/

package com.example.entresabores.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.entresabores.data.listaArticulos
import com.example.entresabores.ui.components.ArticuloItem
import com.example.entresabores.ui.components.BarraSuperior
import com.example.entresabores.ui.components.Pestanas
import com.example.entresabores.ui.components.Separador
import com.example.entresabores.ui.theme.EntreSaboresTheme

@Composable
fun FeedScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        BarraSuperior()
        Pestanas()
        Separador()

        listaArticulos.forEach { articulo ->
            ArticuloItem(articulo = articulo)
            Separador()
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