package com.example.clothing_selection_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.clothing_selection_app.data.repository.WardrobeRepositoryImpl
import com.example.clothing_selection_app.data.repository.WeatherRepositoryImpl
import com.example.clothing_selection_app.data.source.local.db.InMemoryClothe
import com.example.clothing_selection_app.data.source.remove.weather.FakeWeather
import com.example.clothing_selection_app.domain.usecase.AddClotheUseCase
import com.example.clothing_selection_app.domain.usecase.GetCurrentWeatherUseCase
import com.example.clothing_selection_app.domain.usecase.GetWardrobeUseCase
import com.example.clothing_selection_app.domain.usecase.PickOutfitUseCase
import com.example.clothing_selection_app.presentation.PickScreen
import com.example.clothing_selection_app.presentation.PickViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // 1) DataSources
        val wardrobeDataSource = InMemoryClothe()
        val weatherDataSource = FakeWeather()

        // 2) Repository implementations (DATA) -> implement domain interfaces
        val wardrobeRepository = WardrobeRepositoryImpl(wardrobeDataSource)
        val weatherRepository = WeatherRepositoryImpl(weatherDataSource)

        // 3) UseCases (DOMAIN)
        val getWardrobe = GetWardrobeUseCase(wardrobeRepository)
        val addClothe = AddClotheUseCase(wardrobeRepository)
        val getWeather = GetCurrentWeatherUseCase(weatherRepository)
        val pickRandom = PickOutfitUseCase(wardrobeRepository, weatherRepository)

        // 4) ViewModel (Presentation)
        val vm = PickViewModel(
            getWardrobeUseCase = getWardrobe,
            addClotheUseCase = addClothe,
            pickOutfitUseCase = pickRandom,
            getCurrentWeatherUseCase = getWeather
        )

        setContent {
            PickScreen(viewModel = vm)
        }

    }
}

