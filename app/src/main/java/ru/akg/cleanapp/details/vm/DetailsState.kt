package ru.akg.cleanapp.details.vm

import ru.akg.domain.entity.ListElementEntity

sealed class DetailsState {
    data object Loading : DetailsState()
    data class Error(val message: String) : DetailsState()
    data class Content(val element: ListElementEntity) : DetailsState()
}


