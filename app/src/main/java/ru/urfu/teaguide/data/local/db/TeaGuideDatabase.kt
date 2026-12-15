package ru.urfu.teaguide.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [FavoriteDrinkEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TeaGuideDatabase : RoomDatabase() {
    abstract fun favoriteDrinkDao(): FavoriteDrinkDao
}