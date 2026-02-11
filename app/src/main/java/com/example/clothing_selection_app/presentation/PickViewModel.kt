package com.example.clothing_selection_app.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.model.ClotheType
import com.example.clothing_selection_app.domain.model.TemperatureRange
import com.example.clothing_selection_app.domain.model.OutfitResult
import com.example.clothing_selection_app.domain.usecase.AddClotheUseCase
import com.example.clothing_selection_app.domain.usecase.GetCurrentWeatherUseCase
import com.example.clothing_selection_app.domain.usecase.GetWardrobeUseCase
import com.example.clothing_selection_app.domain.usecase.PickOutfitUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "PickViewModel"
class PickViewModel(
    private val getWardrobeUseCase: GetWardrobeUseCase,
    private val addClotheUseCase: AddClotheUseCase,
    private val pickOutfitUseCase: PickOutfitUseCase,
    private val getCurrentWeatherUseCase: GetCurrentWeatherUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(PickUiState())
    val state: StateFlow<PickUiState> = _state

    fun load() {
        viewModelScope.launch {
            val weather = runCatching { getCurrentWeatherUseCase() }.getOrNull()
            val wardrobe = runCatching { getWardrobeUseCase() }.getOrDefault(emptyList())

            _state.update {
                it.copy(
                    weather = weather,
                    wardrobe = wardrobe,
                    message = null
                )
            }
        }
    }

    /** пользователь нажал "Подобрать комплект" */
    fun onPickOutfitClicked() {
        viewModelScope.launch {
            Log.d(TAG, "onPickOutfitClicked()")

            val requiredTypes = _state.value.selectedTypes
            Log.d(TAG, "selectedTypes = $requiredTypes")

            if (requiredTypes.isEmpty()) {
                Log.d(TAG, "No selected types -> show message")
                _state.update { it.copy(message = "Выбери хотя бы один тип одежды") }
                return@launch
            }

            Log.d(TAG, "Calling pickOutfitUseCase(...)")

            val result = runCatching {
                pickOutfitUseCase(requiredTypes)
            }.onFailure { e ->
                Log.e(TAG, "pickOutfitUseCase failed", e)
            }.getOrElse {
                Log.d(TAG, "pickOutfitUseCase returned error")
                _state.update { s -> s.copy(message = "Ошибка подбора одежды") }
                return@launch
            }

            Log.d(
                TAG,
                "pickOutfitUseCase success: " +
                        "picked=${result.outfit.items.keys}, " +
                        "missing=${result.missingTypes}"
            )

            val msg = if (result.missingTypes.isNotEmpty()) {
                "Не хватает: " + result.missingTypes.joinToString { it.name.lowercase() }
            } else null

            _state.update {
                it.copy(
                    outfitResult = result,
                    message = msg
                )
            }

            Log.d(TAG, "State updated successfully")
        }
    }
    /** переключение чекбокса типа (штаны/майка/куртка...) */
    fun onTypeToggle(type: ClotheType, enabled: Boolean) {
        _state.update { s ->
            val newSet = if (enabled) s.selectedTypes + type else s.selectedTypes - type
            s.copy(selectedTypes = newSet)
        }
    }

    fun onNameChange(v: String) = _state.update { it.copy(nameInput = v) }
    fun onPhotoUriChange(v: String) = _state.update { it.copy(photoUriInput = v) }
    fun onTempFromChange(v: String) = _state.update { it.copy(tempFromInput = v) }
    fun onTempToChange(v: String) = _state.update { it.copy(tempToInput = v) }
    fun onTypeChange(v: ClotheType) = _state.update { it.copy(typeInput = v) }

    fun onAddClicked() {
        viewModelScope.launch {
            val s = _state.value

            val from = s.tempFromInput.toIntOrNull()
            val to = s.tempToInput.toIntOrNull()

            if (s.nameInput.isBlank() || from == null || to == null) {
                _state.update { it.copy(message = "Заполни имя и температуру (числа)") }
                return@launch
            }

            val clothe = Clothe(
                id = UUID.randomUUID().toString(),
                name = s.nameInput.trim(),
                photoPath = s.photoUriInput.trim(),
                temperatureRange = TemperatureRange(from = from, to = to),
                type = s.typeInput,
                suitableStates = emptySet() // можно позже сделать выбор в UI
            )

            runCatching { addClotheUseCase(clothe) }
                .onFailure {
                    _state.update { st -> st.copy(message = it.message ?: "Не удалось добавить одежду") }
                    return@launch
                }

            val wardrobe = runCatching { getWardrobeUseCase() }.getOrDefault(emptyList())
            _state.update {
                it.copy(
                    wardrobe = wardrobe,
                    message = "Одежда добавлена",
                    nameInput = "",
                    photoUriInput = "",
                    tempFromInput = "",
                    tempToInput = ""
                )
            }
        }
    }
}
