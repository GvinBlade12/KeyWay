package com.example.keyway.data.model

/**
 * Модель отеля.
 * Описывает основные данные об отеле, которые будут отображаться в списке и на экране деталей.
 */
data class Hotel(
    val id: Int,
    val name: String,
    val city: String,
    val rating: Double,
    val description: String,
    val imageRes: Int // Пока используем локальные ресурсы (drawable)
)
