package com.example.keyway.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.keyway.data.local.dao.BookingDao
import com.example.keyway.data.local.dao.HotelDao
import com.example.keyway.data.local.entity.BookingEntity
import com.example.keyway.data.local.entity.HotelEntity

/**
 * Главная база данных приложения KeyWay.
 * Объединяет все DAO и управляет хранением данных.
 */
@Database(
    entities = [HotelEntity::class, BookingEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun hotelDao(): HotelDao
    abstract fun bookingDao(): BookingDao
}
