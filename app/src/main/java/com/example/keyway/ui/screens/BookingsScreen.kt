package com.example.keyway.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.keyway.data.AppDatabase
import com.example.keyway.data.Booking
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalContext

@Composable
fun BookingsScreen() {
    val context = LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val bookingDao = db.bookingDao()

    var bookings by remember { mutableStateOf(listOf<Booking>()) }
    val scope = rememberCoroutineScope()

    // Загружаем бронирования при запуске
    LaunchedEffect(Unit) {
        scope.launch {
            bookings = bookingDao.getAllBookings()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Мои бронирования", style = MaterialTheme.typography.titleLarge)

        if (bookings.isEmpty()) {
            Text("Бронирований пока нет")
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f) // занимает всё доступное место
            ) {
                items(bookings) { booking ->
                    BookingItem(booking)
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                }
            }
        }

        // Кнопка очистки
        Button(
            onClick = {
                scope.launch {
                    bookingDao.clearAllBookings()
                    bookings = bookingDao.getAllBookings() // обновляем список
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Очистить бронирования")
        }
    }
}

@Composable
fun BookingItem(booking: Booking) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Отель: ${booking.hotelName}", style = MaterialTheme.typography.titleMedium)
        Text("Ночей: ${booking.nights}")
        Text("Итого: ${booking.totalPrice} ₽")
    }
}
