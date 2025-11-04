package com.example.keyway.data.model

/**
 * Перечисление (enum class) для типов номеров.
 */
enum class RoomType(val displayName: String, val pricePerNight: Int) {
    SINGLE("Одноместный", 2000),
    DOUBLE("Двухместный", 3500),
    SUITE("Люкс", 6000)
}
