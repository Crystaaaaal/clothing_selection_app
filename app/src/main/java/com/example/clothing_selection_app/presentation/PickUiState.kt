package com.example.clothing_selection_app.presentation

// presentation/pick/PickUiState.kt

import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.model.ClotheType
import com.example.clothing_selection_app.domain.model.OutfitResult
import com.example.clothing_selection_app.domain.model.Weather

data class PickUiState(
    val wardrobe: List<Clothe> = emptyList(),
    val selected: Clothe? = null,
    val weather: Weather? = null,
    val message: String? = null,
    val selectedTypes: Set<ClotheType> = emptySet(),
    val outfitResult: OutfitResult? = null,

    // поля формы добавления
    val nameInput: String = "",
    val photoUriInput: String = "",
    val tempFromInput: String = "",
    val tempToInput: String = "",
    val typeInput: ClotheType = ClotheType.T_SHIRT
)
