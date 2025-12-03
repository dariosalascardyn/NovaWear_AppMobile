package com.example.proyectonovawear.model

import android.net.Uri

data class Productos (
    val id: Long,
    val nombre: String,
    val precio: Int,
    val descripcion: String,
    val talla: String,
    val imagenUri: Uri? = null


)