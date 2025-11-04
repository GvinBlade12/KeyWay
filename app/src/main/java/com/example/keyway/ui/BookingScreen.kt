package com.example.keyway.ui

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.keyway.data.AppDatabase
import com.example.keyway.data.Booking
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun BookingScreen(
    hotel: Hotel,
    db: AppDatabase,
    onBookingConfirmed: (Int) -> Unit
) {
    var nights by remember { mutableStateOf("1") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Фото отеля
        Card {
            Image(
                painter = painterResource(id = hotel.imageRes),
                contentDescription = hotel.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )
        }

        Text(text = hotel.name, style = MaterialTheme.typography.titleLarge)
        Text(text = hotel.city, style = MaterialTheme.typography.bodyMedium)
        Text(text = "${hotel.pricePerNight} ₽ за ночь", style = MaterialTheme.typography.bodySmall)

        OutlinedTextField(
            value = nights,
            onValueChange = { nights = it.filter { ch -> ch.isDigit() } },
            label = { Text("Количество ночей") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val n = nights.toIntOrNull()
                if (n != null && n > 0) {
                    // Сохраняем бронь в Room
                    CoroutineScope(Dispatchers.IO).launch {
                        db.bookingDao().insertBooking(
                            Booking(
                                hotelName = hotel.name,
                                nights = n,
                                totalPrice = hotel.pricePerNight * n
                            )
                        )
                    }

                    // Показать Toast
                    Toast.makeText(context, "Бронирование сохранено!", Toast.LENGTH_SHORT).show()

                    // Колбэк для возврата на предыдущий экран
                    onBookingConfirmed(n)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Забронировать")
        }
    }
}
