package com.example.keyway

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.keyway.ui.BookingScreen
import com.example.keyway.ui.Hotel
import com.example.keyway.ui.HotelListScreen
import com.example.keyway.ui.WelcomeScreen
import com.example.keyway.ui.screens.BookingsScreen
import com.example.keyway.ui.theme.KeyWayTheme
import com.example.keyway.data.AppDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Получаем базу данных (через синглтон)
        val db = AppDatabase.getDatabase(applicationContext)

        setContent {
            KeyWayTheme {
                val navController = rememberNavController()
                AppNavHost(navController = navController, db = db)
            }
        }
    }
}

@Composable
fun AppNavHost(navController: NavHostController, db: AppDatabase) {
    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        // Экран приветствия
        composable("welcome") {
            WelcomeScreen {
                navController.navigate("hotelList") {
                    popUpTo("welcome") { inclusive = true }
                }
            }
        }

        // Экран списка отелей
        composable("hotelList") {
            val hotels = listOf(
                Hotel(1, "Hotel Aurora", "Москва", 4500, R.drawable.hotel1),
                Hotel(2, "SkyView Inn", "Санкт-Петербург", 5200, R.drawable.hotel2),
                Hotel(3, "Sunny Days", "Сочи", 3900, R.drawable.hotel3)
            )

            HotelListScreen(
                hotels = hotels,
                onHotelClick = { selectedHotel ->
                    navController.navigate("booking/${selectedHotel.id}")
                },
                onBookingsClick = {
                    navController.navigate("myBookings")
                }
            )
        }

        // Экран бронирования с аргументом hotelId
        composable(
            "booking/{hotelId}",
            arguments = listOf(navArgument("hotelId") { type = NavType.IntType })
        ) { backStackEntry ->
            val hotelId = backStackEntry.arguments?.getInt("hotelId")
            val hotels = listOf(
                Hotel(1, "Hotel Aurora", "Москва", 4500, R.drawable.hotel1),
                Hotel(2, "SkyView Inn", "Санкт-Петербург", 5200, R.drawable.hotel2),
                Hotel(3, "Sunny Days", "Сочи", 3900, R.drawable.hotel3)
            )
            val hotel = hotels.find { it.id == hotelId }
            if (hotel != null) {
                BookingScreen(
                    hotel = hotel,
                    db = db,
                    onBookingConfirmed = { nights ->
                        val total = hotel.pricePerNight * nights
                        println("Бронирование: ${hotel.name} на $nights ночей. Сумма: $total ₽")
                        navController.popBackStack()
                    }
                )
            }
        }

        // Экран "Мои бронирования"
        composable("myBookings") {
            BookingsScreen()
        }
    }
}
