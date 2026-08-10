package com.example.entresabores.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Pestanas(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = "Para ti",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF242424)
        )

        Text(
            text = "Recetas",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Text(
            text = "Consejos",
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}