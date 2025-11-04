package com.example.keyway.data.model

/**
 * Модель бронирования.
 * Используется для хранения информации о конкретной брони.
 */
data class Booking(
    val id: Int,
    val hotelId: Int,
    val guestName: String,
    val roomType: RoomType,
    val fromDate: String,
    val toDate: String,
    val totalPrice: Int
)
