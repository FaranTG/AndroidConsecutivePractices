package ru.urfu.teaguide.data.local.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_drinks")
data class FavoriteDrinkEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val categoryName: String,
    val shortDescription: String,
    val fullDescription: String,
    val brewingTemp: String,
    val brewingTime: String,
    val ingredientsSerialized: String,
    val imageUrl: String
)