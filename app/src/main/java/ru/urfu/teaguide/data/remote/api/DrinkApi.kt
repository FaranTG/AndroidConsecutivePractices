package ru.urfu.teaguide.data.remote.api

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import ru.urfu.teaguide.data.remote.dto.FirestoreDocumentDto
import ru.urfu.teaguide.data.remote.dto.FirestoreListResponse

interface DrinkApi {

    @GET("drinks")
    suspend fun getDrinks(
        @Query("orderBy") orderBy: String = "name"
    ): FirestoreListResponse

    @GET("drinks/{id}")
    suspend fun getDrinkById(
        @Path("id") id: String
    ): FirestoreDocumentDto
}