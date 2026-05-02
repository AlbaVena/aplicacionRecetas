package com.example.aplicacionrecetas.model

data class Receta(
    val id: Int,
    val nombre: String,
    val categoria: String,
    val urlFoto: String,
    val ingredientes: List<String>,
    val pasos: List<String>
)
