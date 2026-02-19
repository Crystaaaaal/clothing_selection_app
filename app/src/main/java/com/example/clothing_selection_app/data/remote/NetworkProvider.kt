package com.example.clothing_selection_app.data.remote

import com.example.clothing_selection_app.data.remote.geo.GeoApi
import com.example.clothing_selection_app.data.remote.weather.WeatherApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkProvider {

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttp = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    private fun buildRetrofit(baseUrl: String): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val geoApi: GeoApi by lazy {
        buildRetrofit("https://geocoding-api.open-meteo.com/")
            .create(GeoApi::class.java)
    }

    val weatherApi: WeatherApi by lazy {
        buildRetrofit("https://api.open-meteo.com/")
            .create(WeatherApi::class.java)
    }
}