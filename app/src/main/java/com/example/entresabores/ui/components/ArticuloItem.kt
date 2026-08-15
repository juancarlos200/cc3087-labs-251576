package com.example.entresabores.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.entresabores.model.Article

@Composable
fun ArticuloItem(
    article: Article,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFD98C5F))
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = article.author,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = article.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF242424)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = article.excerpt,
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row {
                Text(
                    text = "${article.readingMinutes} min de lectura",
                    fontSize = 12.sp,
                    color = Color.Gray
                )

                Text(
                    text = " · ${article.date}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFFE5B887))
        )
    }
}