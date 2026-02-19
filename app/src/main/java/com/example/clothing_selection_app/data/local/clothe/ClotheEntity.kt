package com.example.clothing_selection_app.data.local.clothe

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.clothing_selection_app.domain.model.WeatherState

@Entity(tableName = "clothes")
data class ClotheEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val photoPath: String,
    val tempFrom: Int,
    val tempTo: Int,
    val type: String,
    val suitableStates: Set<WeatherState>
)