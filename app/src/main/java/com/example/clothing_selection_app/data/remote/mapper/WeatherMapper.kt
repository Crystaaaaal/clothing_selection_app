package com.example.clothing_selection_app.data.remote.mapper

import android.util.Log
import com.example.clothing_selection_app.data.remote.weather.WeatherDto
import com.example.clothing_selection_app.domain.model.Weather
import com.example.clothing_selection_app.domain.model.WeatherState
import kotlin.math.roundToInt

fun WeatherDto.toDomainHourlyWeather(): List<Weather> {
    val h = hourly ?: run {
        Log.d("WeatherMapper", "hourly is NULL (DTO mismatch / wrong class)")
        return emptyList()
    }

    val time = h.time.orEmpty()
    val temp = h.temperature_2m.orEmpty()
    val feels = h.apparent_temperature.orEmpty()
    val prec = h.precipitation.orEmpty()
    val code = h.weather_code.orEmpty()

    Log.d("WeatherMapper", "sizes: time=${time.size} temp=${temp.size} feels=${feels.size} prec=${prec.size} code=${code.size}")

    val size = listOf(time.size, temp.size, feels.size, prec.size, code.size).minOrNull() ?: 0
    Log.d("WeatherMapper", "min size=$size")

    return (0 until size).map { i ->
        Weather(
            temperature = temp[i].roundToInt(),
            feelsLike = feels[i].roundToInt(),
            weatherState = mapToWeatherState(code[i], prec[i])
        )
    }
}


private fun mapToWeatherState(weatherCode: Int, precipitationMm: Double): WeatherState {
    if (precipitationMm > 0.0) return WeatherState.RAIN

    return when (weatherCode) {
        0 -> WeatherState.SUN                  // clear
        1, 2, 3 -> WeatherState.CLOUDY         // mainly clear/partly cloudy/overcast
        51, 53, 55, 56, 57 -> WeatherState.RAIN // drizzle
        61, 63, 65, 66, 67 -> WeatherState.RAIN // rain
        71, 73, 75, 77, 85, 86 -> WeatherState.RAIN // snow -> считаем как RAIN (осадки)
        80, 81, 82 -> WeatherState.RAIN        // showers
        95, 96, 99 -> WeatherState.RAIN        // thunderstorm
        45, 48 -> WeatherState.CLOUDY          // fog -> пусть будет CLOUDY
        else -> WeatherState.CLOUDY
    }
}