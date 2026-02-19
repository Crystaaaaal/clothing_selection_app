package com.example.clothing_selection_app.presentation

import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.model.ClotheType
import com.example.clothing_selection_app.domain.model.OutfitResult
import com.example.clothing_selection_app.domain.model.Weather

data class PickUiState(
    val wardrobe: List<Clothe> = emptyList(),
    val selected: Clothe? = null,


    val cityInput: String = "Amsterdam",
    val hourlyWeather: List<Weather> = emptyList(),
    val selectedHourIndex: Int = 0,

    val message: String? = null,
    val selectedTypes: Set<ClotheType> = emptySet(),
    val outfitResult: OutfitResult? = null,


    val nameInput: String = "",
    val photoUriInput: String = "",
    val tempFromInput: String = "",
    val tempToInput: String = "",
    val typeInput: ClotheType = ClotheType.T_SHIRT
) {
    val selectedWeather: Weather?
        get() = hourlyWeather.getOrNull(selectedHourIndex)
}
