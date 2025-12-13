package ru.akg.data.di

import androidx.room.Room
import coil.ImageLoader
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import ru.akg.data.database.AppDatabase
import ru.akg.data.database.CatCacheEntity
import ru.akg.data.mapper.CatCacheToDomainMapper
import ru.akg.data.mapper.CatDtoToCacheMapper
import ru.akg.data.network.ApiService
import ru.akg.data.network.response.CatImageDto
import ru.akg.data.repository.ListRepositoryImpl
import ru.akg.domain.entity.ListElementEntity
import ru.akg.domain.mapper.Mapper
import ru.akg.domain.repository.ListRepository
import ru.akg.data.di.DiQualifiers.DTO_TO_CACHE_MAPPER
import ru.akg.data.di.DiQualifiers.CACHE_TO_DOMAIN_MAPPER

val dataModule = module {
    // Network (остается здесь, так как ApiService - деталь реализации)
    single<ApiService> {
        val contentType = "application/json".toMediaType()
        val json = Json { ignoreUnknownKeys = true }
        Retrofit.Builder()
            .baseUrl("https://api.thecatapi.com/")
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
            .create(ApiService::class.java)
    }

    // Database
    single { 
        Room.databaseBuilder(
            androidContext(), 
            AppDatabase::class.java, 
            "app_database"
        ).build() 
    }
    single { get<AppDatabase>().catDao() }

    // ImageLoader
    single {
        ImageLoader.Builder(androidContext())
            .respectCacheHeaders(false) // Важно для некоторых API
            .build()
    }

    // Mappers
    factory<Mapper<CatImageDto, CatCacheEntity>>(DTO_TO_CACHE_MAPPER) { 
        CatDtoToCacheMapper() 
    }
    factory<Mapper<CatCacheEntity, ListElementEntity>>(CACHE_TO_DOMAIN_MAPPER) { 
        CatCacheToDomainMapper() 
    }

    // Repository
    single<ListRepository> { 
        ListRepositoryImpl(
            get(), 
            get(),
            dtoToCacheMapper = get(qualifier = DTO_TO_CACHE_MAPPER),
            cacheToDomainMapper = get(qualifier = CACHE_TO_DOMAIN_MAPPER),
            get(),
            androidContext()
        ) 
    }
}

