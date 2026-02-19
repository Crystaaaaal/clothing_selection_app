package com.example.clothing_selection_app.domain.usecase

import android.util.Log
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.model.ClotheType
import com.example.clothing_selection_app.domain.model.Outfit
import com.example.clothing_selection_app.domain.model.OutfitResult
import com.example.clothing_selection_app.domain.repository.ClotheRepository
import com.example.clothing_selection_app.domain.repository.WeatherRepository

class PickOutfitUseCase(
    private val clotheRepository: ClotheRepository,
    private val weatherRepository: WeatherRepository
) {

    suspend operator fun invoke(requiredTypes: Set<ClotheType>, city: String): OutfitResult {
        Log.i("PickOutfitUseCase", "Получение аутфита")
        val weather = weatherRepository.getCurrentWeather(city)
        val temperature = weather[0].feelsLike


        val allClothes = clotheRepository.getAllClothes()

        val selected = mutableMapOf<ClotheType, Clothe>()
        val missing = mutableSetOf<ClotheType>()

        for (type in requiredTypes) {
            val candidates = allClothes.filter { it.type == type && it.temperatureRange.contains(temperature) }
            if (candidates.isEmpty()) {
                missing.add(type)
            } else {
                selected[type] = candidates.random()
            }
        }

        return OutfitResult(
            outfit = Outfit(items = selected),
            missingTypes = missing
        )
    }
}