package ru.urfu.teaguide.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.model.DrinkCategory

interface DrinkRepository {
    suspend fun getDrinks(): List<Drink>
    suspend fun getDrinkById(id: Int): Drink?

    // DataStore
    fun observeSelectedCategory(): Flow<DrinkCategory?>
    suspend fun saveSelectedCategory(category: DrinkCategory?)

    // Room
    fun observeFavoriteDrinks(): Flow<List<Drink>>
    suspend fun toggleFavorite(drink: Drink)
}