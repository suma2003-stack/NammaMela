package com.example.nammamelavv

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import androidx.compose.ui.graphics.Color
import com.example.nammamelavv.DarkRed
import com.example.nammamelavv.DarkBg
import com.example.nammamelavv.Gold

@Composable
fun ConfirmationScreen(navController: NavController, viewModel: MainViewModel) {
    Column(Modifier.fillMaxSize().background(DarkBg), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        ScreenHeader(AppState.t("ದೃಢೀಕರಣ", "CONFIRMATION"))
        Text(AppState.t("ಬುಕಿಂಗ್ ಯಶಸ್ವಿಯಾಗಿದೆ!", "BOOKING SUCCESSFUL!"), color = Color.White, fontSize = 24.sp)
        Text(AppState.t("ಆಸನ ಸಂಖ್ಯೆ: ", "Seat Number: ") + AppState.selectedSeat, color = Gold, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(30.dp))
        Button(onClick = { navController.navigate("home") }, colors = ButtonDefaults.buttonColors(DarkRed)) {
            Text(AppState.t("ಹೋಮ್ ಪುಟಕ್ಕೆ", "BACK TO HOME"))
        }
    }
}