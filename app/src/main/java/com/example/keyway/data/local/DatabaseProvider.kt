package com.example.keyway.data.local

import android.content.Context
import androidx.room.Room

/**
 * Простой синглтон для доступа к базе данных.
 */
object DatabaseProvider {
    private var instance: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        return instance ?: synchronized(this) {
            val db = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "keyway_db"
            )
                .fallbackToDestructiveMigration() // При изменении структуры БД просто очищает её
                .build()
            instance = db
            db
        }
    }
}
