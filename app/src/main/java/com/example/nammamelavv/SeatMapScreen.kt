package com.example.nammamelavv

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 6 & 7. SEAT MAP (BEFORE & AFTER SELECTION)
@Composable
fun SeatMapScreen(onConfirm: () -> Unit) {
    val rows = listOf("A", "B", "C", "D", "E", "F")

    Column(Modifier.fillMaxSize().background(DarkBg).padding(16.dp)) {
        // This helper function centers the title at the top
        ScreenHeader(AppState.t("ಆಸನಗಳನ್ನು ಆರಿಸಿ", "SELECT SEATS"))

        Text(
            text = AppState.t("ಪರದೆ ಈ ಕಡೆ", "SCREEN THIS SIDE"),
            color = Color.Gray,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(8),
            modifier = Modifier.weight(1f).padding(top = 20.dp)
        ) {
            rows.forEach { row ->
                items(8) { col ->
                    val id = "$row${col + 1}"
                    // This checks if the seat is currently selected
                    val isSelected = AppState.selectedSeat == id

                    Box(
                        modifier = Modifier
                            .padding(3.dp)
                            .aspectRatio(1f)
                            // GREEN if available, YELLOW if selected
                            .background(
                                if (isSelected) Color.Yellow else Color(0xFF4CAF50),
                                RoundedCornerShape(4.dp)
                            )
                            .clickable { AppState.selectedSeat = id },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("${col + 1}", color = Color.Black, fontSize = 12.sp)
                    }
                }
            }
        }

        Button(
            onClick = { if (AppState.selectedSeat != null) onConfirm() },
            modifier = Modifier.fillMaxWidth().height(60.dp),
            colors = ButtonDefaults.buttonColors(Gold)
        ) {
            Text(
                text = AppState.t("ಮುಂದುವರಿಯಿರಿ", "PROCEED"),
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }
    }
}