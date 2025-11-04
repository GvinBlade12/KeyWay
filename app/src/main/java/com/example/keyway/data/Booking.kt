package com.example.keyway.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val hotelName: String,
    val nights: Int,
    val totalPrice: Int
)
