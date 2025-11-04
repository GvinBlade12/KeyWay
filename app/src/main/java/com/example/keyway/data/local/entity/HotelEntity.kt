package com.example.keyway.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Таблица "hotels"
 * Хранит список отелей (название, город, рейтинг и т.п.)
 */
@Entity(tableName = "hotels")
data class HotelEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val city: String,
    val rating: Double,
    val description: String,
    val imageRes: Int
)
