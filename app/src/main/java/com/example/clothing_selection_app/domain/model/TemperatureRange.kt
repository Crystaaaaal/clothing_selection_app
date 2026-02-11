package com.example.clothing_selection_app.domain.model

data class TemperatureRange(
    val from: Int,
    val to: Int
){
    fun contains(temperature: Int): Boolean {
        return temperature in from..to
    }
}