package com.example.nammamela

import androidx.room.Entity
import androidx.room.PrimaryKey

// The "Cast" row for Screen 2
data class DramaCast(
    val name: String,
    val drama: String,
    val amount: Int,
    val time: String
)

// The Database Entity for Screen 3 (Seats)
@Entity(tableName = "seats")
data class Seat(
    @PrimaryKey val id: Int,
    val label: String,
    val isReserved: Boolean = false
)

// Navigation Routes
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object BookingTable : Screen("booking")
    object SeatSelection : Screen("seats")
    object Feedback : Screen("feedback")
}