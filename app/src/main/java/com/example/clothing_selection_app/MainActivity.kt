package com.example.clothing_selection_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room
import com.example.clothing_selection_app.data.repository.ClotheRepositoryImpl
import com.example.clothing_selection_app.data.repository.WeatherRepositoryImpl
import com.example.clothing_selection_app.data.local.AppDatabase
import com.example.clothing_selection_app.data.local.clothe.ClotheLocalDataSource

import com.example.clothing_selection_app.data.remote.NetworkProvider
import com.example.clothing_selection_app.domain.usecase.AddClotheUseCase
import com.example.clothing_selection_app.domain.usecase.GetCurrentWeatherUseCase
import com.example.clothing_selection_app.domain.usecase.GetClotheUseCase
import com.example.clothing_selection_app.domain.usecase.PickOutfitUseCase
import com.example.clothing_selection_app.presentation.PickScreen
import com.example.clothing_selection_app.presentation.PickViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 1) ROOM: создаём базу
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "clothing.db"
        )
            .fallbackToDestructiveMigration()
            .build()

        // 2) LocalDataSource через DAO
        val wardrobeLocal = ClotheLocalDataSource(db.clotheDao())

        // 3) Repositories
        val wardrobeRepository = ClotheRepositoryImpl(wardrobeLocal)


        val weatherRepository = WeatherRepositoryImpl(
            geoApi = NetworkProvider.geoApi,
            weatherApi = NetworkProvider.weatherApi
        )

        // 4) UseCases
        val getWardrobe = GetClotheUseCase(wardrobeRepository)
        val addClothe = AddClotheUseCase(wardrobeRepository)


        val getHourlyWeather = GetCurrentWeatherUseCase(weatherRepository)

        val pickOutfit = PickOutfitUseCase(wardrobeRepository, weatherRepository)

        // 5) ViewModel
        val vm = PickViewModel(
            getClotheUseCase = getWardrobe,
            addClotheUseCase = addClothe,
            pickOutfitUseCase = pickOutfit,
            getHourlyWeatherByCityUseCase = getHourlyWeather
        )

        setContent {
            PickScreen(viewModel = vm)
        }
    }
}
