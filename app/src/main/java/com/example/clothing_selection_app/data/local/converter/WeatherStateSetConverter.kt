package com.example.clothing_selection_app.data.local.converter

import androidx.room.TypeConverter
import com.example.clothing_selection_app.domain.model.WeatherState

class WeatherStateSetConverter {

    @TypeConverter
    fun fromSet(value: Set<WeatherState>): String{
        return value.joinToString (",") {it.name}
    }

    @TypeConverter
    fun toSet(value: String): Set<WeatherState>{
        if (value.isBlank()) return emptySet()
        return value.split(",").map { WeatherState.valueOf(it) }.toSet()
    }
}