package ru.urfu.teaguide.data.local.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDrinkDao {

    @Query("SELECT * FROM favorite_drinks ORDER BY name ASC")
    fun observeAllFavorites(): Flow<List<FavoriteDrinkEntity>>

    @Query("SELECT * FROM favorite_drinks WHERE id = :id LIMIT 1")
    suspend fun getFavoriteById(id: Int): FavoriteDrinkEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(drink: FavoriteDrinkEntity)

    @Query("DELETE FROM favorite_drinks WHERE id = :id")
    suspend fun deleteFavoriteById(id: Int)
}