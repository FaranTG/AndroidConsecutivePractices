package ru.urfu.teaguide.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import ru.urfu.teaguide.data.local.datastore.FilterDataStore
import ru.urfu.teaguide.data.local.db.FavoriteDrinkDao
import ru.urfu.teaguide.data.mapper.toDomain
import ru.urfu.teaguide.data.mapper.toEntity
import ru.urfu.teaguide.data.remote.api.DrinkApi
import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.model.DrinkCategory
import ru.urfu.teaguide.domain.repository.DrinkRepository

class NetworkDrinkRepositoryImpl(
    private val api: DrinkApi,
    private val filterDataStore: FilterDataStore,
    private val favoriteDao: FavoriteDrinkDao
) : DrinkRepository {

    override suspend fun getDrinks(): List<Drink> = withContext(Dispatchers.IO) {
        val response = api.getDrinks()
        response.documents.mapNotNull { it.toDomain() }
    }

    override suspend fun getDrinkById(id: Int): Drink? = withContext(Dispatchers.IO) {
        favoriteDao.getFavoriteById(id)?.toDomain()
            ?: api.getDrinkById(id.toString()).toDomain()
    }

    override fun observeSelectedCategory(): Flow<DrinkCategory?> {
        return filterDataStore.observeSelectedCategory()
    }

    override suspend fun saveSelectedCategory(category: DrinkCategory?) {
        filterDataStore.saveSelectedCategory(category)
    }

    override fun observeFavoriteDrinks(): Flow<List<Drink>> {
        return favoriteDao.observeAllFavorites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun toggleFavorite(drink: Drink) = withContext(Dispatchers.IO) {
        val existing = favoriteDao.getFavoriteById(drink.id)
        if (existing != null) {
            favoriteDao.deleteFavoriteById(drink.id)
        } else {
            favoriteDao.insertFavorite(drink.toEntity())
        }
    }
}