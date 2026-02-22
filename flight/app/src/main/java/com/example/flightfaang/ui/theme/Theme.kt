package com.example.flightfaang.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun FlightTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(),
        content = content
    )
}
