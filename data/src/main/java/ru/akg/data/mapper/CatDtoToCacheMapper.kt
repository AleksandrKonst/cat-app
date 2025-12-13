package ru.akg.data.mapper

import ru.akg.data.database.CatCacheEntity
import ru.akg.data.network.response.CatImageDto
import ru.akg.domain.mapper.Mapper

/**
 * Маппер для преобразования сетевой модели CatImageDto в модель кэша CatCacheEntity.
 */
class CatDtoToCacheMapper : Mapper<CatImageDto, CatCacheEntity> {
    override fun map(input: CatImageDto): CatCacheEntity {
        return CatCacheEntity(id = input.id, url = input.url)
    }
}

