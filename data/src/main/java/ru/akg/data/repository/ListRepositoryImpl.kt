package ru.akg.data.repository

import ru.akg.data.mapper.toDomain
import ru.akg.data.network.ApiService
import ru.akg.domain.entity.ListElementEntity
import ru.akg.domain.repository.ListRepository

class ListRepositoryImpl(
    private val apiService: ApiService
) : ListRepository {
    override suspend fun getElements(): Result<List<ListElementEntity>> {
        return try {
            val dtoList = apiService.getCatImages()
            Result.success(dtoList.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getElementById(id: String): Result<ListElementEntity> {
        return try {
            val dto = apiService.getCatImageById(id)
            Result.success(dto.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

