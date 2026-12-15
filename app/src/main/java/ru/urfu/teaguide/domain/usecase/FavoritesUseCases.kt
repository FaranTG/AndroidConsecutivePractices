package ru.urfu.teaguide.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.repository.DrinkRepository

class ObserveFavoriteDrinksUseCase(
    private val repository: DrinkRepository
) {
    operator fun invoke(): Flow<List<Drink>> = repository.observeFavoriteDrinks()
}

class ToggleFavoriteDrinkUseCase(
    private val repository: DrinkRepository
) {
    suspend operator fun invoke(drink: Drink) {
        repository.toggleFavorite(drink)
    }
}