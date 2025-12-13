package ru.akg.data.mapper

import ru.akg.data.database.CatCacheEntity
import ru.akg.domain.entity.ListElementEntity
import ru.akg.domain.mapper.Mapper

/**
 * Маппер для преобразования модели кэша CatCacheEntity в доменную модель ListElementEntity.
 */
class CatCacheToDomainMapper : Mapper<CatCacheEntity, ListElementEntity> {
    override fun map(input: CatCacheEntity): ListElementEntity {
        return ListElementEntity(
            id = input.id,
            title = "Cat #${input.id}",
            image = input.url,
            like = input.isLiked
        )
    }
}

