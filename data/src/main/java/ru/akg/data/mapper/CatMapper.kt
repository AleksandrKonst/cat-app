package ru.akg.data.mapper

import ru.akg.data.network.response.CatImageDto
import ru.akg.domain.entity.ListElementEntity

fun CatImageDto.toDomain(): ListElementEntity {
    return ListElementEntity(
        id = this.id,
        title = "Cat #$id", // Генерируем простое название
        image = this.url,
        like = false // По умолчанию 'like' выключен
    )
}

