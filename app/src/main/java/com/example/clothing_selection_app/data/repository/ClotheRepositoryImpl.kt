package com.example.clothing_selection_app.data.repository

import android.util.Log
import com.example.clothing_selection_app.data.local.mapper.ClotheMapper
import com.example.clothing_selection_app.data.local.clothe.ClotheLocalDataSource
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.repository.ClotheRepository


private const val TAG = "ClotheRepositoryImpl"

class ClotheRepositoryImpl(
    private val local: ClotheLocalDataSource
) : ClotheRepository {

    override suspend fun getAllClothes(): List<Clothe> {
        Log.d(TAG, "getAllClothes()")

        val result = local.getAll().map { ClotheMapper.toDomain(it) }

        Log.d(TAG, "getAllClothes -> size=${result.size}")
        return result
    }

    override suspend fun addClothe(clothe: Clothe) {
        Log.d(TAG, "addClothe -> ${clothe.name} (${clothe.type})")

        local.upsert(ClotheMapper.toEntity(clothe))
    }

    override suspend fun removeClothe(clotheId: String) {
        Log.d(TAG, "removeClothe -> id=$clotheId")

        local.deleteById(clotheId)
    }
}
