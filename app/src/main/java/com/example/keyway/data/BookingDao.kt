package com.example.keyway.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface BookingDao {

    @Insert
    suspend fun insertBooking(booking: Booking)

    @Query("SELECT * FROM bookings")
    suspend fun getAllBookings(): List<Booking>

    @Query("DELETE FROM bookings")
    suspend fun clearAllBookings()
}
