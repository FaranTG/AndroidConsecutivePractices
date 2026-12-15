package ru.urfu.teaguide.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import ru.urfu.teaguide.domain.model.DrinkCategory

private val Context.filterDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "drink_filter_settings"
)

class FilterDataStore(
    private val context: Context
) {
    private val categoryKey = stringPreferencesKey("selected_category")

    fun observeSelectedCategory(): Flow<DrinkCategory?> {
        return context.filterDataStore.data.map { preferences ->
            when (preferences[categoryKey]) {
                DrinkCategory.TEA.name -> DrinkCategory.TEA
                DrinkCategory.COFFEE.name -> DrinkCategory.COFFEE
                else -> null
            }
        }
    }

    suspend fun saveSelectedCategory(category: DrinkCategory?) = withContext(Dispatchers.IO) {
        context.filterDataStore.edit { preferences ->
            if (category == null) {
                preferences.remove(categoryKey)
            } else {
                preferences[categoryKey] = category.name
            }
        }
    }
}