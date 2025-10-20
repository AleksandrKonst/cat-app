package ru.akg.cleanapp.di

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import ru.akg.cleanapp.details.vm.DetailsViewModel
import ru.akg.cleanapp.main.vm.MainViewModel
import ru.akg.data.network.ApiService
import ru.akg.data.repository.ListRepositoryImpl
import ru.akg.domain.repository.ListRepository

val appModule = module {
    // ViewModels
    viewModel { MainViewModel(listRepository = get()) }

    viewModel { params ->
        DetailsViewModel(
            savedStateHandle = params.get(),
            listRepository = get()
        )
    }

    // Network
    single<ApiService> {
        val contentType = "application/json".toMediaType()
        val json = Json { ignoreUnknownKeys = true }
        Retrofit.Builder()
            .baseUrl("https://api.thecatapi.com/")
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
            .create(ApiService::class.java)
    }

    // Repository
    single<ListRepository> { ListRepositoryImpl(apiService = get()) }
}
