package com.example.clothing_selection_app.domain.model

data class Weather(
    val temperature: Int,
    val feelsLike: Int,
    val weatherState :WeatherState
)
