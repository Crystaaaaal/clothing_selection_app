package com.example.clothing_selection_app.domain.model

data class Outfit(
    val items: Map<ClotheType, Clothe>
)