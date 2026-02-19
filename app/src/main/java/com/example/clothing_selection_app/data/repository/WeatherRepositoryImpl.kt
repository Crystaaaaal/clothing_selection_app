package com.example.clothing_selection_app.data.repository

import android.util.Log

import com.example.clothing_selection_app.data.remote.geo.GeoApi
import com.example.clothing_selection_app.data.remote.mapper.toDomainHourlyWeather
import com.example.clothing_selection_app.data.remote.weather.WeatherApi
import com.example.clothing_selection_app.domain.model.Weather
import com.example.clothing_selection_app.domain.repository.WeatherRepository



private const val TAG = "WeatherRepository"

class WeatherRepositoryImpl(
    private val geoApi: GeoApi,
    private val weatherApi: WeatherApi
) : WeatherRepository {

    override suspend fun getCurrentWeather(city: String): List<Weather> {

        Log.d(TAG, "Request weather for city=$city")

        //Получаем координаты по названию города
        val geoResponse = geoApi.searchCity(city)

        val location = geoResponse.results?.firstOrNull()
            ?: throw IllegalArgumentException("City not found: $city")

        val lat = location.latitude
            ?: throw IllegalStateException("Latitude missing")

        val lon = location.longitude
            ?: throw IllegalStateException("Longitude missing")

        Log.d(TAG, "Coordinates: lat=$lat lon=$lon")

        //Запрашиваем почасовой прогноз
        val weatherDto = weatherApi.getHourlyToday(
            lat = lat,
            lon = lon
        )

        //Маппим в domain
        val result = weatherDto.toDomainHourlyWeather()

        Log.d(TAG, "Weather loaded. Hours count=${result.size}")

        return result
    }
}