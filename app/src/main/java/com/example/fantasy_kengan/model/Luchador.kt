package com.example.fantasy_kengan.model

// Un documento de Firestore representa un combate de un luchador.
// El id es un hash estable del identificador del documento: lo usamos en Navigation 3.
data class Luchador(
    val id: Int,
    val nombre: String,
    val empresa: String,
    val estilos: List<String>,
    val puntos: Int,
    val empresaRival: String,
    val fecha: String,
    val imagen: Int,
    val ownerUid: String = "",
    val imagenUrl: String = "",
    val firestoreId: String = ""
)
