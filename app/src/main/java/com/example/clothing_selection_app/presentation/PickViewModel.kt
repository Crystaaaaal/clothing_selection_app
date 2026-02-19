package com.example.clothing_selection_app.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.model.ClotheType
import com.example.clothing_selection_app.domain.model.TemperatureRange
import com.example.clothing_selection_app.domain.usecase.AddClotheUseCase
import com.example.clothing_selection_app.domain.usecase.GetClotheUseCase
import com.example.clothing_selection_app.domain.usecase.GetCurrentWeatherUseCase

import com.example.clothing_selection_app.domain.usecase.PickOutfitUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "PickViewModel"

class PickViewModel(
    private val getClotheUseCase: GetClotheUseCase,
    private val addClotheUseCase: AddClotheUseCase,
    private val pickOutfitUseCase: PickOutfitUseCase,
    private val getHourlyWeatherByCityUseCase: GetCurrentWeatherUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(PickUiState())
    val state: StateFlow<PickUiState> = _state

    fun load() {
        viewModelScope.launch {
            val wardrobe = runCatching { getClotheUseCase() }.getOrDefault(emptyList())
            _state.update { it.copy(wardrobe = wardrobe, message = null) }

            // чтобы при старте сразу тянуть погоду по дефолтному городу
            loadWeather()
        }
    }

    fun onCityChange(v: String) = _state.update { it.copy(cityInput = v) }

    fun onHourSelect(index: Int) {
        _state.update { s ->
            val safe = index.coerceIn(0, (s.hourlyWeather.size - 1).coerceAtLeast(0))
            s.copy(selectedHourIndex = safe)
        }
    }

    fun loadWeather() {
        viewModelScope.launch {
            val city = _state.value.cityInput.trim()
            if (city.isEmpty()) {
                _state.update { it.copy(message = "Введи город") }
                return@launch
            }

            Log.d(TAG, "loadWeather city=$city")

            val hourly = runCatching { getHourlyWeatherByCityUseCase(city) }
                .onFailure { e -> Log.e(TAG, "getHourlyWeatherByCityUseCase failed", e) }
                .getOrElse {
                    _state.update { it.copy(hourlyWeather = emptyList(), message = "Не удалось загрузить погоду") }
                    return@launch
                }

            _state.update {
                it.copy(
                    hourlyWeather = hourly,
                    selectedHourIndex = 0,
                    message = if (hourly.isEmpty()) "Погода не найдена" else null
                )
            }
        }
    }

    /** пользователь нажал "Подобрать комплект" */
    fun onPickOutfitClicked() {
        viewModelScope.launch {
            Log.d(TAG, "onPickOutfitClicked()")
            val city = _state.value.cityInput.trim()
            val requiredTypes = _state.value.selectedTypes
            if (requiredTypes.isEmpty()) {
                _state.update { it.copy(message = "Выбери хотя бы один тип одежды") }
                return@launch
            }


            val result = runCatching { pickOutfitUseCase(requiredTypes,city ) }
                .onFailure { e -> Log.e(TAG, "pickOutfitUseCase failed", e) }
                .getOrElse {
                    _state.update { s -> s.copy(message = "Ошибка подбора одежды") }
                    return@launch
                }

            val msg = if (result.missingTypes.isNotEmpty()) {
                "Не хватает: " + result.missingTypes.joinToString { it.name.lowercase() }
            } else null

            _state.update { it.copy(outfitResult = result, message = msg) }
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
                suitableStates = emptySet()
            )

            runCatching { addClotheUseCase(clothe) }
                .onFailure {
                    _state.update { st -> st.copy(message = it.message ?: "Не удалось добавить одежду") }
                    return@launch
                }

            val wardrobe = runCatching { getClotheUseCase() }.getOrDefault(emptyList())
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
