package com.example.clothing_selection_app.data.source.local.db.dao

import com.example.clothing_selection_app.data.source.local.db.entity.ClotheEntity



interface ClotheDao {

    // @Query("SELECT * FROM clothes")
    suspend fun getAll(): List<ClotheEntity>

    // @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: ClotheEntity)

    // @Query("DELETE FROM clothes WHERE id = :id")
    suspend fun deleteById(id: String)
}