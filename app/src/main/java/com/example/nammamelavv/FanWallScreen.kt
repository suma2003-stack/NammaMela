package com.example.nammamelavv

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun FanWallScreen(navController: NavController) {
    // 1. State for the text user is currently typing
    var userFeedback by remember { mutableStateOf("") }

    // 2. A list of messages that updates the UI when changed
    // Starting with your original two messages
    val messages = remember {
        mutableStateListOf(
            "Ravi: Amazing performance! 👏",
            "Lakshmi: Comedy was super! 😂"
        )
    }

    Column(Modifier.fillMaxSize().background(DarkBg)) {
        ScreenHeader(AppState.t("ಅಭಿಮಾನಿಗಳ ಗೋಡೆ", "FAN WALL"))

        // 3. Message Display Area (Scrollable)
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 20.dp)
        ) {
            items(messages) { message ->
                Text(
                    text = message,
                    color = Color.White,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                HorizontalDivider(color = Color.DarkGray, thickness = 0.5.dp)
            }
        }

        // 4. Feedback Input Area
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
            shape = MaterialTheme.shapes.extraSmall // Flat bottom look
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .navigationBarsPadding() // Ensures it sits above system nav bar
                    .imePadding(), // Moves up when keyboard appears
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = userFeedback,
                    onValueChange = { userFeedback = it },
                    placeholder = { Text(AppState.t("ನಿಮ್ಮ ಅನಿಸಿಕೆ ತಿಳಿಸಿ...", "Write a comment..."), color = Color.Gray) },
                    modifier = Modifier.weight(1f),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Gold
                    )
                )

                Spacer(Modifier.width(8.dp))

                Button(
                    onClick = {
                        if (userFeedback.isNotBlank()) {
                            // Add the new message to the list
                            messages.add("You: $userFeedback")
                            userFeedback = "" // Clear the input
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkRed)
                ) {
                    Text(AppState.t("ಕಳುಹಿಸಿ", "SEND"))
                }
            }
        }
    }
}