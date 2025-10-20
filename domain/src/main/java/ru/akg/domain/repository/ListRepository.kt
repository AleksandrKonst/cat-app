package ru.akg.domain.repository

import ru.akg.domain.entity.ListElementEntity

interface ListRepository {
    suspend fun getElements(): Result<List<ListElementEntity>>
    suspend fun getElementById(id: String): Result<ListElementEntity>
}

