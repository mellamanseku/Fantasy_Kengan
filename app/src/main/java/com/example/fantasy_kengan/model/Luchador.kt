package com.example.fantasy_kengan.model

data class Luchador (
    val id: Int,
    val nombre: String,
    val empresa: String,
    val estilos: List<String>,
    val puntos: Int,
    val empresaRival: String,
    val fecha: String,
    val imagen: Int
)