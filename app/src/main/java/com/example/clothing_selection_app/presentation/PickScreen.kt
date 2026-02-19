package com.example.clothing_selection_app.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.model.ClotheType
import com.example.clothing_selection_app.domain.model.OutfitResult

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PickScreen(viewModel: PickViewModel) {

    val state by viewModel.state.collectAsState()
    LaunchedEffect(Unit) { viewModel.load() }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Подбор одежды") }) }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {


            item {
                Card {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Погода по городу (почасово)", style = MaterialTheme.typography.titleMedium)

                        OutlinedTextField(
                            value = state.cityInput,
                            onValueChange = viewModel::onCityChange,
                            label = { Text("Город") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(onClick = { viewModel.loadWeather() }) {
                                Text("Загрузить погоду")
                            }
                            OutlinedButton(onClick = { viewModel.load() }) {
                                Text("Обновить всё")
                            }
                        }
                    }
                }
            }


            item {
                Card {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Выбранный час", style = MaterialTheme.typography.titleMedium)

                        val w = state.selectedWeather
                        if (w == null) {
                            Text("Нет данных о погоде")
                        } else {
                            Text("Температура: ${w.temperature}°C")
                            Text("Ощущается как: ${w.feelsLike}°C")
                            Text("Состояние: ${w.weatherState}")
                        }
                    }
                }
            }


            item {
                Card {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Почасовой прогноз (сегодня)", style = MaterialTheme.typography.titleMedium)

                        if (state.hourlyWeather.isEmpty()) {
                            Text("Нет почасовых данных")
                        } else {
                            // Выводим 24 часа: кнопки выбора + кратко по погоде
                            state.hourlyWeather.forEachIndexed { index, w ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    val selected = index == state.selectedHourIndex
                                    AssistChip(
                                        onClick = { viewModel.onHourSelect(index) },
                                        label = { Text(if (selected) "Час ${index} ✓" else "Час $index") }
                                    )
                                    Text("${w.temperature}°C, ощущ. ${w.feelsLike}°C, ${w.weatherState}")
                                }
                            }
                        }
                    }
                }
            }

            // Выбор типов одежды (чекбоксы)
            item {
                Card {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Что ты сегодня наденешь?", style = MaterialTheme.typography.titleMedium)

                        ClotheType.values().forEach { type ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                val checked = state.selectedTypes.contains(type)
                                Checkbox(
                                    checked = checked,
                                    onCheckedChange = { enabled -> viewModel.onTypeToggle(type, enabled) }
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(type.name)
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(onClick = { viewModel.onPickOutfitClicked() }) {
                                Text("Подобрать комплект")
                            }
                        }
                    }
                }
            }

            // Сообщение/ошибка
            item {
                state.message?.let { msg ->
                    AssistChip(
                        onClick = { /* no-op */ },
                        label = { Text(msg) }
                    )
                }
            }

            // Результат подбора комплекта
            item {
                Card {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Результат подбора", style = MaterialTheme.typography.titleMedium)

                        val result: OutfitResult? = state.outfitResult
                        if (result == null || result.outfit.items.isEmpty()) {
                            Text("Пока ничего не подобрано")
                        } else {
                            result.outfit.items.entries.forEach { (type, clothe) ->
                                Text(type.name, style = MaterialTheme.typography.labelLarge)
                                ClotheRow(clothe)
                                Spacer(Modifier.height(8.dp))
                            }

                            if (result.missingTypes.isNotEmpty()) {
                                Text(
                                    text = "Не хватает: " + result.missingTypes.joinToString { it.name.lowercase() },
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }

            // Форма добавления одежды
            item {
                Card {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Добавить одежду", style = MaterialTheme.typography.titleMedium)

                        OutlinedTextField(
                            value = state.nameInput,
                            onValueChange = viewModel::onNameChange,
                            label = { Text("Название") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = state.photoUriInput,
                            onValueChange = viewModel::onPhotoUriChange,
                            label = { Text("Фото URI/Path (можно пусто)") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            OutlinedTextField(
                                value = state.tempFromInput,
                                onValueChange = viewModel::onTempFromChange,
                                label = { Text("Погода от") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = state.tempToInput,
                                onValueChange = viewModel::onTempToChange,
                                label = { Text("Погода до") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.weight(1f)
                            )
                        }

                        ClotheTypeDropdown(
                            value = state.typeInput,
                            onChange = viewModel::onTypeChange
                        )

                        Button(
                            onClick = { viewModel.onAddClicked() },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Добавить")
                        }
                    }
                }
            }

            // Список гардероба
            item {
                Text("Весь гардероб (${state.wardrobe.size})", style = MaterialTheme.typography.titleMedium)
            }

            items(state.wardrobe) { item ->
                Card {
                    Column(Modifier.padding(12.dp)) { ClotheRow(item) }
                }
            }
        }
    }
}

@Composable
private fun ClotheRow(clothe: Clothe) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text("${clothe.name} • ${clothe.type}", style = MaterialTheme.typography.titleSmall)
        Text("Температура: ${clothe.temperatureRange.from}..${clothe.temperatureRange.to}°C")
        if (clothe.photoPath.isNotBlank()) Text("Фото: ${clothe.photoPath}")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ClotheTypeDropdown(
    value: ClotheType,
    onChange: (ClotheType) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = value.name,
            onValueChange = {},
            readOnly = true,
            label = { Text("Тип") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            ClotheType.values().forEach { type ->
                DropdownMenuItem(
                    text = { Text(type.name) },
                    onClick = {
                        onChange(type)
                        expanded = false
                    }
                )
            }
        }
    }
}
