package com.example.proyectonovawear.controller

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.proyectonovawear.model.Chat
import com.example.proyectonovawear.model.Mensaje

class ChatViewModel : ViewModel() {
    private val _chats = mutableStateListOf<Chat>()
    val chats: List<Chat> get() = _chats

    fun getChatForProduct(productoId: Long, productoNombre: String): Chat {
        val existing = _chats.find { it.productoId == productoId }
        if (existing != null) return existing

        // chat vacío sin mensajes predefinidos
        val nuevo = Chat(productoId = productoId, productoNombre = productoNombre)
        _chats.add(nuevo)
        return nuevo

    }

    fun addMessage(productoId: Long, productoNombre: String, mensaje: Mensaje) {
        val chat = getChatForProduct(productoId, productoNombre)
        chat.mensajes.add(mensaje)
    }
}