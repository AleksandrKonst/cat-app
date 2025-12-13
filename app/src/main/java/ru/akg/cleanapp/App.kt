package ru.akg.cleanapp

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.workmanager.koin.workManagerFactory
import org.koin.core.context.startKoin
import ru.akg.cleanapp.di.appModule
import ru.akg.data.di.dataModule

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            // Эта функция регистрирует KoinWorkerFactory,
            // чтобы Koin мог создавать экземпляры Worker'ов
            workManagerFactory()
            // Загружаем все модули нашего приложения
            modules(appModule, dataModule)
        }
    }
}

