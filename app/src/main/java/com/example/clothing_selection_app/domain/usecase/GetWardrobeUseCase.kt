package com.example.clothing_selection_app.domain.usecase

import android.util.Log
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.repository.WardrobeRepository

class GetWardrobeUseCase(
    private val wardrobeRepository: WardrobeRepository
) {

    suspend operator fun invoke(): List<Clothe> {
        Log.i("GetWardrobeUseCase", "Получение всей одежды")
        return wardrobeRepository.getAllClothes()
    }
}