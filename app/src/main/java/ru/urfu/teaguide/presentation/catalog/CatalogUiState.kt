package ru.urfu.teaguide.presentation.catalog

import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.model.DrinkCategory

data class CatalogUiState(
    val drinks: List<Drink> = emptyList(),
    val filteredDrinks: List<Drink> = emptyList(),
    val favoriteDrinks: List<Drink> = emptyList(),
    val filteredFavoriteDrinks: List<Drink> = emptyList(),
    val favoriteIds: Set<Int> = emptySet(),
    val selectedCategory: DrinkCategory? = null,
    val isFavoritesOnly: Boolean = false,
    val isFilterDialogVisible: Boolean = false,
    val hasActiveFilterBadge: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)