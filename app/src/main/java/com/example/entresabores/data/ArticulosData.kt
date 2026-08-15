package com.example.entresabores.data

import com.example.entresabores.model.Article

val articleList = listOf(
    Article(
        author = "Camila Torres",
        title = "El secreto para que la pasta quede perfecta",
        excerpt = "Pequeños detalles que pueden cambiar por completo el resultado de tu pasta.",
        readingMinutes = 5,
        date = "8 ago",
        isAuthorFollowed = true,
        isFeatured = false
    ),
    Article(
        author = "Mateo Ruiz",
        title = "Tres desayunos fáciles para empezar el día",
        excerpt = "Ideas rápidas y sencillas para preparar algo rico sin pasar horas en la cocina.",
        readingMinutes = 4,
        date = "5 ago",
        isAuthorFollowed = false,
        isFeatured = true
    ),
    Article(
        author = "Valeria López",
        title = "Cómo mejorar una hamburguesa hecha en casa",
        excerpt = "Ingredientes simples y algunos trucos para conseguir mucho más sabor.",
        readingMinutes = 6,
        date = "1 ago",
        isAuthorFollowed = true,
        isFeatured = true
    )
)