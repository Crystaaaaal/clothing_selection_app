package com.example.clothing_selection_app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.clothing_selection_app.data.local.clothe.ClotheDao
import com.example.clothing_selection_app.data.local.clothe.ClotheEntity
import com.example.clothing_selection_app.data.local.converter.WeatherStateSetConverter

@Database(
    entities = [ClotheEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(WeatherStateSetConverter::class)
abstract class AppDatabase: RoomDatabase(){
    abstract fun clotheDao(): ClotheDao
}