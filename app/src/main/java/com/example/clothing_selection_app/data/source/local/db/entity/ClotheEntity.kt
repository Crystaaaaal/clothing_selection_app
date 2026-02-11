package com.example.clothing_selection_app.data.source.local.db.entity

// Если будешь использовать Room — раскомментируй аннотации
// import androidx.room.Entity
// import androidx.room.PrimaryKey

// @Entity(tableName = "clothes")
data class ClotheEntity(
    // @PrimaryKey
    val id: String,
    val name: String,
    val photoUri: String,
    val tempFrom: Int,
    val tempTo: Int,
    val type: String
)