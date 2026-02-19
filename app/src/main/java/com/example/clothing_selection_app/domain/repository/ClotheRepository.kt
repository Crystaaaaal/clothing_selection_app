package com.example.clothing_selection_app.domain.repository

import com.example.clothing_selection_app.domain.model.Clothe

interface ClotheRepository {
    suspend fun getAllClothes(): List<Clothe>
    suspend fun addClothe(clothe: Clothe)
    suspend fun removeClothe(clotheId: String)

}