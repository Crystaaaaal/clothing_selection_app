package com.example.clothing_selection_app.domain.usecase

import android.util.Log
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.repository.ClotheRepository

class GetClotheUseCase(
    private val clotheRepository: ClotheRepository
) {

    suspend operator fun invoke(): List<Clothe> {
        Log.i("GetClotheUseCase", "Получение всей одежды")
        return clotheRepository.getAllClothes()
    }
}