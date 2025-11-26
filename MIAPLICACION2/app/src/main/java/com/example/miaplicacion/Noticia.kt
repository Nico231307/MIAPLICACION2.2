package com.example.miaplicacion

import java.util.Date

data class Noticia(
    val titulo: String = "",
    val resumen: String = "",
    val contenido: String = "",
    val autor: String = "",
    val fecha: Date = Date()
)
