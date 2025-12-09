package com.example.ecommerce.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel

class ThemeViewModel : ViewModel() {
    var bgToggle by mutableStateOf(false)
        private set
    val DarkBg = Color(0xFF1A1A1A)
    val DarkSurface = Color(0xFF1E1E1E)
    val darkBlue = Color(0xFF0A1A2F)
    val TextPrimary = Color.White
    val TextSecondary = Color(0xFFB3B3B3)
    val Accent = Color(0xFF4C8BF5)
    fun toggleBg(){
        bgToggle  = !bgToggle
    }

}