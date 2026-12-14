package ru.urfu.teaguide.presentation.catalog

import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.model.DrinkCategory

data class CatalogUiState(
    val drinks: List<Drink> = emptyList(),
    val selectedCategory: DrinkCategory? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    val filteredDrinks: List<Drink>
        get() = if (selectedCategory == null) {
            drinks
        } else {
            drinks.filter { it.category == selectedCategory }
        }
}