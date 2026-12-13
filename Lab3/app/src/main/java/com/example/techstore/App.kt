package com.example.techstore

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.techstore.navigation.AppNavigation

@Composable
fun App() {
    val colors = lightColorScheme(
        primary = Color(0xFF3446CA),
        primaryContainer = Color(0xFFE2E6FF),
        onPrimaryContainer = Color(0xFF22349F),
        surface = Color.White,
        onSurface = Color(0xFF171E35),
        onSurfaceVariant = Color(0xFF525C72),
        background = Color(0xFFF3F5FC)
    )
    MaterialTheme(colorScheme = colors) {
        Surface(Modifier.fillMaxSize(), color = colors.background, contentColor = colors.onSurface) {
            Box(Modifier.safeDrawingPadding()) { AppNavigation() }
        }
    }
}
