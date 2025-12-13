package ru.akg.domain.usecase

import ru.akg.domain.repository.ListRepository

/**
 * TICKET-001: Use Case для переключения статуса лайкнуто у элемента
 */
class ToggleLikeUseCase(
    private val listRepository: ListRepository
) : UseCase<String, Unit> {
    
    override fun execute(data: String) {
        throw UnsupportedOperationException("Use executeSuspend instead")
    }

    suspend fun executeSuspend(elementId: String) {
        listRepository.toggleLike(elementId)
    }
}

