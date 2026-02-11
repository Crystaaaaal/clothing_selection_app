package com.example.clothing_selection_app.data.repository

import android.util.Log
import com.example.clothing_selection_app.data.mapper.ClotheMapper
import com.example.clothing_selection_app.data.source.local.db.InMemoryClothe
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.repository.WardrobeRepository


private const val TAG = "WardrobeRepository"

class WardrobeRepositoryImpl(
    private val localDataSource: InMemoryClothe
) : WardrobeRepository {

    override suspend fun getAllClothes(): List<Clothe> {
        Log.d(TAG, "getAllClothes() called")

        val clothes = localDataSource.getAll()

        Log.d(
            TAG,
            "getAllClothes(): returned ${clothes.size} items -> ${
                clothes.joinToString { "${it.type}:${it.name}" }
            }"
        )

        return clothes
    }

    override suspend fun addClothe(clothe: Clothe) {
        Log.d(
            TAG,
            "addClothe(): id=${clothe.id}, name=${clothe.name}, type=${clothe.type}, temp=${clothe.temperatureRange}"
        )

        localDataSource.add(clothe)

        Log.d(TAG, "addClothe(): successfully added")
    }

    override suspend fun removeClothe(clotheId: String) {
        Log.d(TAG, "removeClothe(): id=$clotheId")

        localDataSource.removeById(clotheId)

        Log.d(TAG, "removeClothe(): completed")
    }
}

