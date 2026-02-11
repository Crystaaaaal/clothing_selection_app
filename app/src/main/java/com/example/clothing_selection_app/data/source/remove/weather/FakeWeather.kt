package com.example.clothing_selection_app.data.source.remove.weather

import android.util.Log
import com.example.clothing_selection_app.domain.model.Weather
import com.example.clothing_selection_app.domain.model.WeatherState

private const val TAG = "FakeWeather"

class FakeWeather {

    suspend fun getCurrentWeather(): Weather {
        Log.d(TAG, "getCurrentWeather() called")

        val weather = Weather(
            temperature = 10,
            feelsLike = 7,
            weatherState = WeatherState.CLOUDY
        )

        Log.d(
            TAG,
            "returning weather: temp=${weather.temperature}, " +
                    "feelsLike=${weather.feelsLike}, " +
                    "state=${weather.weatherState}"
        )

        return weather
    }
}