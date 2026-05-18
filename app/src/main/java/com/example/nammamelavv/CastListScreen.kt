package com.example.nammamelavv

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore
import androidx.navigation.NavController

@Composable
fun CastListScreen(navController: NavController ) {

    var actor by remember { mutableStateOf("") }
    var comedian by remember { mutableStateOf("") }
    var singer by remember { mutableStateOf("") }

    val db = FirebaseFirestore.getInstance()

    // REALTIME LISTENER
    LaunchedEffect(Unit) {
        db.collection("drama")
            .document("today")
            .addSnapshotListener { value, _ ->
                if (value != null && value.exists()) {
                    actor = value.getString("actor") ?: ""
                    comedian = value.getString("comedian") ?: ""
                    singer = value.getString("singer") ?: ""
                }
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .padding(16.dp)
    ) {

        ScreenHeader(AppState.t("ಕಲಾವಿದರು", "CAST LIST"))

        Spacer(Modifier.height(20.dp))

        CastCard("🎭 Actor", actor)
        CastCard("😂 Comedian", comedian)
        CastCard("🎤 Singer", singer)
    }
}

@Composable
fun CastCard(title: String, name: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A1A1A)
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = title,
                color = Gold,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text = name.ifEmpty { "Not Updated" },
                color = Color.White,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}