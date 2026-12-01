package com.example.ua03_b3jpc.ui.views

data class Destino(
    val id: Int,
    val nombre: String,
    val pais: String,
    val descripcion: String = ""
)

val destinosEjemplo = listOf(
    Destino(1, "Kioto", "Japón", "Templos tradicionales, jardines y calles históricas."),
    Destino(2, "Lisboa", "Portugal", "Miradores sobre el Tajo, tranvías y gastronomía."),
    Destino(3, "Reikiavik", "Islandia", "Geiseres, aguas termales y paisajes volcánicos.")
)
