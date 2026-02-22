package com.example.flightfaang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.flightfaang.ui.screens.FlightScreen
import com.example.flightfaang.ui.theme.FlightTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FlightTheme {
                FlightScreen()
            }
        }
    }
}
