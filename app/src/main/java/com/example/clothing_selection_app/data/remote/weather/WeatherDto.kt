package com.example.clothing_selection_app.data.remote.weather

import com.google.gson.annotations.SerializedName


data class WeatherDto(
    @SerializedName("hourly") val hourly: HourlyDto?
)

data class HourlyDto(
    @SerializedName("time") val time: List<String>?,
    @SerializedName("temperature_2m") val temperature_2m: List<Double>?,
    @SerializedName("apparent_temperature") val apparent_temperature: List<Double>?,
    @SerializedName("precipitation") val precipitation: List<Double>?,
    @SerializedName("weather_code") val weather_code: List<Int>?
)