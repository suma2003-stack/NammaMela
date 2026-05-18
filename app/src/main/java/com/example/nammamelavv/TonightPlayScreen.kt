package com.example.nammamelavv

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun TonightPlayScreen(navController: NavController) {

    var dramaName by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var venue by remember { mutableStateOf("") }

    var actor by remember { mutableStateOf("") }
    var comedian by remember { mutableStateOf("") }
    var singer by remember { mutableStateOf("") }

    val db = FirebaseFirestore.getInstance()

    // REALTIME FIRESTORE
    LaunchedEffect(Unit) {

        db.collection("drama")
            .document("today")
            .addSnapshotListener { value, _ ->

                if (value != null && value.exists()) {

                    dramaName = value.getString("dramaName") ?: ""
                    time = value.getString("time") ?: ""
                    venue = value.getString("venue") ?: ""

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
            .padding(20.dp)
    ) {

        ScreenHeader(AppState.t("ನಾಟಕದ ವಿವರ", "TONIGHT PLAY"))

        Spacer(Modifier.height(20.dp))

        Text("🎭 $dramaName", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(10.dp))

        Text("⏰ $time", color = Gold, fontSize = 18.sp)

        Text("📍 $venue", color = Color.Gray, fontSize = 16.sp)

        Spacer(Modifier.height(20.dp))

        RoleRow("🎭 Actor", actor)
        RoleRow("😂 Comedian", comedian)
        RoleRow("🎤 Singer", singer)

        Spacer(Modifier.height(30.dp))

        Button(
            onClick = { navController.navigate("seat_map") },
            colors = ButtonDefaults.buttonColors(containerColor = DarkRed)
        ) {
            Text(AppState.t("ಸೀಟ್ ಬುಕ್", "BOOK SEATS"))
        }
    }
}

@Composable
fun RoleRow(title: String, name: String) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, color = Gold)
        Text(name.ifEmpty { "-" }, color = Color.White)
    }
}