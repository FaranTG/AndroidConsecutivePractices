package ru.urfu.teaguide.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.urfu.teaguide.data.mapper.toDomain
import ru.urfu.teaguide.data.remote.api.DrinkApi
import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.repository.DrinkRepository

class NetworkDrinkRepositoryImpl(
    private val api: DrinkApi
) : DrinkRepository {

    override suspend fun getDrinks(): List<Drink> = withContext(Dispatchers.IO) {
        val response = api.getDrinks()
        response.documents.mapNotNull { it.toDomain() }
    }

    override suspend fun getDrinkById(id: Int): Drink? = withContext(Dispatchers.IO) {
        api.getDrinkById(id.toString()).toDomain()
    }
}