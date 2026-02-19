package com.example.clothing_selection_app.domain.usecase

import android.util.Log
import com.example.clothing_selection_app.domain.model.Weather
import com.example.clothing_selection_app.domain.repository.WeatherRepository

class GetCurrentWeatherUseCase(
    private val weatherRepository: WeatherRepository
) {

    suspend operator fun invoke(city :String): List<Weather> {
        Log.i("GetCurrentWeatherUseCase", "Получение погоды")
        return weatherRepository.getCurrentWeather(city)

    }
}