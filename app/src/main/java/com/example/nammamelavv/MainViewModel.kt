package com.example.nammamelavv
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf

class MainViewModel : ViewModel() {
    var selectedSeat = mutableStateOf("")
    var selectedDrama = mutableStateOf("")
    var userName = mutableStateOf("")
    var userPhone = mutableStateOf("")

    fun setSeat(seat: String) { selectedSeat.value = seat }
    fun setDrama(drama: String) { selectedDrama.value = drama }
    fun setUser(name: String, phone: String) {
        userName.value = name
        userPhone.value = phone
    }
}