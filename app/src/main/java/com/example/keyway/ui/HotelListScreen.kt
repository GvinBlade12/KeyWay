package com.example.keyway.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.keyway.R
import java.io.Serializable

data class Hotel(
    val id: Int,
    val name: String,
    val city: String,
    val pricePerNight: Int,
    val imageRes: Int
) : Serializable


@Composable
fun HotelListScreen(
    hotels: List<Hotel>,
    onHotelClick: (Hotel) -> Unit,
    onBookingsClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        // Кнопка "Мои бронирования"
        Button(
            onClick = { onBookingsClick() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Мои бронирования")
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(hotels) { hotel ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .clickable { onHotelClick(hotel) },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(hotel.imageRes),
                            contentDescription = hotel.name,
                            modifier = Modifier
                                .size(80.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(hotel.name, style = MaterialTheme.typography.titleMedium)
                            Text(hotel.city, style = MaterialTheme.typography.bodyMedium)
                            Text("${hotel.pricePerNight} ₽/ночь", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
        }
    }
}

