package ru.akg.cleanapp.di

import androidx.work.WorkManager
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.androidx.workmanager.dsl.worker
import org.koin.dsl.module
import ru.akg.cleanapp.details.vm.DetailsViewModel
import ru.akg.cleanapp.main.vm.MainViewModel
import ru.akg.cleanapp.workers.FilterWorker
import ru.akg.domain.usecase.GetCatsUseCase
import ru.akg.domain.usecase.GetCatsByIdUseCase
import ru.akg.domain.usecase.ToggleLikeUseCase

val appModule = module {
    // Use Cases
    factory { GetCatsUseCase(get()) }
    factory { GetCatsByIdUseCase(get()) }
    factory { ToggleLikeUseCase(get()) } // TICKET-001

    // WorkManager
    single { WorkManager.getInstance(androidContext()) }

    // Workers
    worker { FilterWorker(get(), get(), get()) }

    // ViewModels
    viewModel { MainViewModel(get(), get()) }

    viewModel { params ->
        DetailsViewModel(
            getCatsByIdUseCase = get<GetCatsByIdUseCase>(),
            workManager = get(),
            savedStateHandle = params.get()
        )
    }
}
