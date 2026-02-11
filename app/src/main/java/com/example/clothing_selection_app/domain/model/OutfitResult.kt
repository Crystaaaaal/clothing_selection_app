package com.example.clothing_selection_app.domain.model


data class OutfitResult(
    val outfit: Outfit,                      // что удалось подобрать
    val missingTypes: Set<ClotheType> = emptySet()  // чего не хватило
) {
    val isComplete: Boolean get() = missingTypes.isEmpty()
}
