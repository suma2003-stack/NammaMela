package com.example.nammamelavv

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object LanguageManager {

    // Current selected language
    private val _language = MutableStateFlow("EN")

    val language: StateFlow<String> = _language

    // Change language
    fun setLanguage(lang: String) {
        _language.value = lang
    }

    // Translation helper
    fun text(
        english: String,
        kannada: String,
        lang: String
    ): String {

        return if (lang == "KN") {
            kannada
        } else {
            english
        }
    }
}