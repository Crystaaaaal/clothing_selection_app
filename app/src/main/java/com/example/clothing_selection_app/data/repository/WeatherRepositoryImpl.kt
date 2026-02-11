package com.example.clothing_selection_app.data.repository

import android.util.Log
import com.example.clothing_selection_app.data.source.remove.weather.FakeWeather
import com.example.clothing_selection_app.domain.model.Weather
import com.example.clothing_selection_app.domain.repository.WeatherRepository



private const val TAG = "WeatherRepository"
class WeatherRepositoryImpl(
    private val weatherDataSource: FakeWeather
) : WeatherRepository {

    override suspend fun getCurrentWeather(): Weather {
        Log.d(TAG, "getCurrentWeather() called")

        val weather = weatherDataSource.getCurrentWeather()

        Log.d(
            TAG,
            "getCurrentWeather(): " +
                    "temp=${weather.temperature}, " +
                    "feelsLike=${weather.feelsLike}, " +
                    "state=${weather.weatherState}"
        )

        return weather
    }
}
