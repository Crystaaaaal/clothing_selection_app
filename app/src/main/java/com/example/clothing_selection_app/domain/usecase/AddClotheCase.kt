package com.example.clothing_selection_app.domain.usecase

import android.util.Log
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.repository.WardrobeRepository

class AddClotheUseCase(
    private val wardrobeRepository: WardrobeRepository
) {

    suspend operator fun invoke(clothe: Clothe) {
        Log.i("AddClotheUseCase", "Добавление одежды")
        validate(clothe)
        wardrobeRepository.addClothe(clothe)
    }

    private fun validate(clothe: Clothe) {
        Log.i("AddClotheUseCase", "Валидация одежды")
        require(clothe.name.isNotBlank()) {
            "Название одежды не может быть пустым"
        }

        require(clothe.temperatureRange.from <= clothe.temperatureRange.to) {
            "Некорректный диапазон температуры"
        }
    }
}