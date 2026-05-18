package com.example.nammamelavv

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * This is a reusable component used across all 10 screens.
 * it ensures the screen title is always centered and consistent.
 */
@Composable
fun ScreenHeader(title: String) {
    Text(
        text = title,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 15.dp, bottom = 10.dp),
        textAlign = TextAlign.Center,
        color = Gold, // This accesses the Gold color defined in MainActivity
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    )
}

