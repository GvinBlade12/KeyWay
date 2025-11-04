package com.example.keyway.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Таблица "bookings"
 * Хранит все брони пользователей.
 */
@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val hotelId: Int,
    val guestName: String,
    val roomType: String,
    val fromDate: String,
    val toDate: String,
    val totalPrice: Int
)
