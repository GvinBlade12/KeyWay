package com.example.keyway.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.keyway.data.local.entity.HotelEntity

/**
 * DAO для работы с таблицей отелей.
 */
@Dao
interface HotelDao {

    @Query("SELECT * FROM hotels")
    suspend fun getAllHotels(): List<HotelEntity>

    @Query("SELECT * FROM hotels WHERE id = :hotelId")
    suspend fun getHotelById(hotelId: Int): HotelEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHotels(hotels: List<HotelEntity>)
}
