package ru.urfu.teaguide.di

import com.chuckerteam.chucker.api.ChuckerInterceptor
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import ru.urfu.teaguide.data.remote.api.DrinkApi

private const val BASE_URL =
    "https://firestore.googleapis.com/v1/projects/teaguide-urfu/databases/(default)/documents/"

val networkModule = module {
    single {
        Json {
            ignoreUnknownKeys = true
            isLenient = true
        }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(ChuckerInterceptor.Builder(androidContext()).build())
            .build()
    }

    single {
        val json: Json = get()
        val contentType = "application/json".toMediaType()

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(get())
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
    }

    single<DrinkApi> {
        get<Retrofit>().create(DrinkApi::class.java)
    }
}