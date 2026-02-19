package com.example.clothing_selection_app.data.remote.geo

import retrofit2.http.GET
import retrofit2.http.Query

interface GeoApi {

    @GET("v1/search")
    suspend fun searchCity(
        @Query("name") city: String,
        @Query("count") count: Int = 1,
        @Query("language") language: String = "en",
        @Query("format") format: String = "json"
    ): GeoDto
}