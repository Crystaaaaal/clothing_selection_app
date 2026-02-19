package com.example.clothing_selection_app.data.local.clothe

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
@Dao
interface ClotheDao {

    @Query("SELECT * FROM clothes")
    suspend fun getAll(): List<ClotheEntity>

    @Query("SELECT * FROM clothes")
    fun observeAll(): Flow<List<ClotheEntity>>

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun upsert(entity: ClotheEntity)

    @Query("DELETE FROM clothes WHERE id = :id")
    suspend fun deleteById(id: String) : Int
}