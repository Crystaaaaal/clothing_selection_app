package com.example.clothing_selection_app.data.source.local.db

import android.util.Log
import com.example.clothing_selection_app.data.source.local.db.entity.ClotheEntity
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.model.ClotheType
import com.example.clothing_selection_app.domain.model.TemperatureRange


private const val TAG = "InMemoryClothe"
class InMemoryClothe {
    private val clothesMemory = mutableListOf(
        // PANTS
        Clothe(
            id = "pants_1",
            name = "Джинсы",
            photoPath = "",
            temperatureRange = TemperatureRange(from = -5, to = 15),
            type = ClotheType.PANTS,
            suitableStates = emptySet()
        ),
        Clothe(
            id = "pants_2",
            name = "Летние штаны",
            photoPath = "",
            temperatureRange = TemperatureRange(from = 10, to = 30),
            type = ClotheType.PANTS,
            suitableStates = emptySet()
        ),

        // T_SHIRT
        Clothe(
            id = "tshirt_1",
            name = "Белая майка",
            photoPath = "",
            temperatureRange = TemperatureRange(from = 15, to = 30),
            type = ClotheType.T_SHIRT,
            suitableStates = emptySet()
        ),
        Clothe(
            id = "tshirt_2",
            name = "Футболка с длинным рукавом",
            photoPath = "",
            temperatureRange = TemperatureRange(from = 5, to = 20),
            type = ClotheType.T_SHIRT,
            suitableStates = emptySet()
        ),

        // JACKET
        Clothe(
            id = "jacket_1",
            name = "Лёгкая куртка",
            photoPath = "",
            temperatureRange = TemperatureRange(from = 5, to = 15),
            type = ClotheType.JACKET,
            suitableStates = emptySet()
        ),
        Clothe(
            id = "jacket_2",
            name = "Зимняя куртка",
            photoPath = "",
            temperatureRange = TemperatureRange(from = -20, to = 5),
            type = ClotheType.JACKET,
            suitableStates = emptySet()
        ),

        // SHOES
        Clothe(
            id = "shoes_1",
            name = "Кроссовки",
            photoPath = "",
            temperatureRange = TemperatureRange(from = 5, to = 25),
            type = ClotheType.SHOES,
            suitableStates = emptySet()
        ),
        Clothe(
            id = "shoes_2",
            name = "Зимние ботинки",
            photoPath = "",
            temperatureRange = TemperatureRange(from = -20, to = 5),
            type = ClotheType.SHOES,
            suitableStates = emptySet()
        ),

        // HAT
        Clothe(
            id = "hat_1",
            name = "Кепка",
            photoPath = "",
            temperatureRange = TemperatureRange(from = 15, to = 30),
            type = ClotheType.HAT,
            suitableStates = emptySet()
        ),
        Clothe(
            id = "hat_2",
            name = "Тёплая шапка",
            photoPath = "",
            temperatureRange = TemperatureRange(from = -20, to = 5),
            type = ClotheType.HAT,
            suitableStates = emptySet()
        )
    )


    suspend fun getAll(): List<Clothe> {
        Log.d(TAG, "getAll(): size=${clothesMemory.size}")
        return clothesMemory.toList()
    }

    suspend fun add(clothe: Clothe) {
        Log.d(TAG, "add(): ${clothe.type} - ${clothe.name}")
        clothesMemory.add(clothe)
    }

    suspend fun removeById(id: String) {
        Log.d(TAG, "removeById(): id=$id (before=${clothesMemory.size})")
        clothesMemory.removeAll { it.id == id }
        Log.d(TAG, "removeById(): after=${clothesMemory.size}")
    }

}