package com.example.nammamelavv

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LanguageScreen(onNext: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "SELECT LANGUAGE / ಆಯ್ಕೆಮಾಡಿ",
            color = Color.White,
            fontSize = 22.sp
        )

        Spacer(Modifier.height(30.dp))

        Button(
            onClick = {
                AppState.selectedLanguage = "KN"
                onNext()
            },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(Color(0xFF8B0000)) // DarkRed fix
        ) {
            Text("ಕನ್ನಡ (KANNADA)", fontSize = 18.sp)
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                AppState.selectedLanguage = "EN"
                onNext()
            },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(Color.DarkGray)
        ) {
            Text("ENGLISH", fontSize = 18.sp)
        }
    }
}