package com.example.flightfaang.viewmodel

import androidx.lifecycle.ViewModel
import com.example.flightfaang.model.Flight

class FlightViewModel : ViewModel() {

    fun getFlight(): Flight {
        return Flight(
            "AI203",
            "BLR",
            "08:45 AM",
            "DEL",
            "11:30 AM"
        )
    }
}
