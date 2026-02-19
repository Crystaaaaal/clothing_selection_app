package com.example.clothing_selection_app.data.remote.geo

data class GeoDto(
    val results: List<GeoResultDto>?
)

data class GeoResultDto(
    val name: String?,
    val latitude: Double?,
    val longitude: Double?,
    val country: String?
)