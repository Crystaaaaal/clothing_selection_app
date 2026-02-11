package com.example.clothing_selection_app.domain.model

import android.health.connect.datatypes.units.Temperature

data class Clothe(
    val id: String,
    val name: String,
    val photoPath: String,
    val temperatureRange: TemperatureRange,
    val type: ClotheType,
    val suitableStates: Set<WeatherState>
)