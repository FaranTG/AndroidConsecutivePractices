package ru.urfu.teaguide.presentation.details

import ru.urfu.teaguide.domain.model.Drink

data class DrinkDetailsUiState(
    val drink: Drink? = null,
    val isFavorite: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)