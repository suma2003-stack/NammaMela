package com.example.nammamelavv

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.database.FirebaseDatabase

@Composable
fun SeatSelectionScreen(viewModel: MainViewModel, navController: NavController) {
    val dbSeats = FirebaseDatabase.getInstance().getReference("seats")
    val seats = (1..30).map { "A$it" }
    var selectedSeat by remember { mutableStateOf("") }
    val lang by LanguageManager.language.collectAsState()

    Column(Modifier.fillMaxSize().background(DarkBg).padding(16.dp)) {
        Text(LanguageManager.text("Select Seat", "ಆಸನವನ್ನು ಆರಿಸಿ", lang), color = Gold)
        LazyVerticalGrid(columns = GridCells.Fixed(4)) {
            items(seats) { seat ->
                Box(modifier = Modifier.size(60.dp).background(if(selectedSeat == seat) Color.Green else Color.Gray)
                    .clickable {
                        selectedSeat = seat
                        viewModel.setSeat(seat)
                    }, contentAlignment = Alignment.Center) {
                    Text(seat, color = Color.White)
                }
            }
        }
        Button(onClick = { navController.navigate(Screen.Confirmation.route) },
            modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(DarkRed)) {
            Text(LanguageManager.text("CONFIRM", "ದೃಢೀಕರಿಸಿ", lang))
        }
    }
}