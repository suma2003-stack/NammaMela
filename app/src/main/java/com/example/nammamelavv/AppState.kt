package com.example.nammamelavv

import androidx.compose.runtime.*

// The "Brain" of the app
object AppState {
    // Default language is Kannada
    var selectedLanguage by mutableStateOf("KN")

    // Tracks selected seat (e.g., "B4")
    var selectedSeat by mutableStateOf<String?>(null)

    // Translation Helper: Returns Kannada or English string
    fun t(kn: String, en: String): String {
        return if (selectedLanguage == "KN") kn else en
    }
}
