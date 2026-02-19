package com.example.clothing_selection_app.data.remote.weather

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("v1/forecast")
    suspend fun getHourlyToday(
        @Query("latitude") lat: Double,
        @Query("longitude") lon: Double,
        @Query("hourly")
        hourly: String = "temperature_2m,apparent_temperature,precipitation,weather_code",
        @Query("forecast_days") forecastDays: Int = 1,
        @Query("timezone") timezone: String = "Europe/Amsterdam"
    ): WeatherDto
}