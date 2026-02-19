package com.example.clothing_selection_app.domain.repository

import com.example.clothing_selection_app.domain.model.Weather

interface WeatherRepository {
    suspend fun getCurrentWeather(city: String): List<Weather>
}