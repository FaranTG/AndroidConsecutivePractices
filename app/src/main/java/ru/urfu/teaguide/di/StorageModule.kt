package ru.urfu.teaguide.di

import androidx.room.Room
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import ru.urfu.teaguide.data.cache.FilterBadgeCache
import ru.urfu.teaguide.data.local.datastore.FilterDataStore
import ru.urfu.teaguide.data.local.db.TeaGuideDatabase

val storageModule = module {
    single { FilterBadgeCache() }
    single { FilterDataStore(androidContext()) }

    single {
        Room.databaseBuilder(
            androidContext(),
            TeaGuideDatabase::class.java,
            "teaguide_database.db"
        ).build()
    }

    single { get<TeaGuideDatabase>().favoriteDrinkDao() }
}