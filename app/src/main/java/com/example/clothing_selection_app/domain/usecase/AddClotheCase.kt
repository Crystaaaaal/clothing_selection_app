package com.example.clothing_selection_app.domain.usecase

import android.util.Log
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.repository.ClotheRepository

class AddClotheUseCase(
    private val clotheRepository: ClotheRepository
) {

    suspend operator fun invoke(clothe: Clothe) {
        Log.i("AddClotheUseCase", "Добавление одежды")
        validate(clothe)
        clotheRepository.addClothe(clothe)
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