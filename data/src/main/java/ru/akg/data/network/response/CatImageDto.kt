package ru.akg.data.network.response

import kotlinx.serialization.Serializable

@Serializable
data class CatImageDto(
    val id: String,
    val url: String
)


