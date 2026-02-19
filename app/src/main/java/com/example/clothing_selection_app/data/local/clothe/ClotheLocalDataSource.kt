package com.example.clothing_selection_app.data.local.clothe

class ClotheLocalDataSource(
    private val dao: ClotheDao
) {

    suspend fun getAll(): List<ClotheEntity> {
        return dao.getAll()
    }

    suspend fun upsert(entity: ClotheEntity) {
        dao.upsert(entity)
    }

    suspend fun deleteById(id: String) {
        dao.deleteById(id)
    }
}