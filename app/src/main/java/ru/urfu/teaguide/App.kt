package ru.urfu.teaguide

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import ru.urfu.teaguide.di.mainModule
import ru.urfu.teaguide.di.networkModule
import ru.urfu.teaguide.di.storageModule

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@App)
            modules(networkModule, storageModule, mainModule)
        }
    }
}