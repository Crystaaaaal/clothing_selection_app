package com.example.clothing_selection_app.data.mapper

import com.example.clothing_selection_app.data.source.local.db.entity.ClotheEntity
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.model.ClotheType
import com.example.clothing_selection_app.domain.model.TemperatureRange


object ClotheMapper {

    fun toDomain(entity: ClotheEntity): Clothe {
        TODO("Map ClotheEntity -> Clothe")
    }

    fun toEntity(domain: Clothe): ClotheEntity {
        TODO("Map Clothe -> ClotheEntity")
    }

    fun toType(value: String): ClotheType {
        TODO("String -> ClotheType (enum)")
    }

    fun fromType(type: ClotheType): String {
        TODO("ClotheType -> String")
    }

    fun toRange(from: Int, to: Int): TemperatureRange {
        TODO("Create TemperatureRange")
    }
}
