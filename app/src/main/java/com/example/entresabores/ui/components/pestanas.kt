package com.example.entresabores.ui.components

import androidx.compose.foundation.clickable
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
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        val tabs = listOf("Para ti", "Siguiendo", "Destacados")

        tabs.forEach { tab ->
            Text(
                text = tab,
                fontSize = 14.sp,
                fontWeight = if (selectedTab == tab) {
                    FontWeight.Bold
                } else {
                    FontWeight.Normal
                },
                color = if (selectedTab == tab) {
                    Color(0xFF242424)
                } else {
                    Color.Gray
                },
                modifier = Modifier.clickable {
                    onTabSelected(tab)
                }
            )
        }
    }
}