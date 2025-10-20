package ru.akg.cleanapp.details.vm

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import ru.akg.cleanapp.details.DetailsScreenRoute
import ru.akg.domain.entity.ListElementEntity
import ru.akg.domain.repository.ListRepository

class DetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val listRepository: ListRepository
) : ViewModel() {
    private val _state = MutableStateFlow<DetailsState>(DetailsState.Loading)
    val state: StateFlow<DetailsState> get() = _state

    init {
        viewModelScope.launch {
            val routeInfo = savedStateHandle.toRoute<DetailsScreenRoute>()
            val elementId = routeInfo.id
            
            // Используем новый метод для получения конкретного элемента по ID (в гайде этого нет, но по старому работать не будет)
            listRepository.getElementById(elementId)
                .onSuccess { element ->
                    _state.emit(DetailsState.Content(element))
                }
                .onFailure { error ->
                    _state.emit(DetailsState.Error(error.localizedMessage ?: "Ошибка загрузки данных"))
                }
        }
    }
}