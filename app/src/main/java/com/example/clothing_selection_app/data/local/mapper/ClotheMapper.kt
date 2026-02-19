package com.example.clothing_selection_app.data.local.mapper

import com.example.clothing_selection_app.data.local.clothe.ClotheEntity
import com.example.clothing_selection_app.domain.model.Clothe
import com.example.clothing_selection_app.domain.model.ClotheType
import com.example.clothing_selection_app.domain.model.TemperatureRange


object ClotheMapper {

    fun toDomain(entity: ClotheEntity): Clothe {
        return Clothe(
            id =  entity.id,
            name =  entity.name,
            photoPath = entity.photoPath,
            temperatureRange = TemperatureRange(from = entity.tempFrom , to = entity.tempTo),
            type = ClotheType.valueOf(entity.type),
            suitableStates = entity.suitableStates
        )
    }

    fun toEntity(domain: Clothe): ClotheEntity {
        return ClotheEntity(
            id =  domain.id,
            name = domain.name,
            photoPath = domain.photoPath ,
            tempFrom = domain.temperatureRange.from ,
            tempTo = domain.temperatureRange.to,
            type =  domain.type.name,
            suitableStates = domain.suitableStates
        )
    }
}


