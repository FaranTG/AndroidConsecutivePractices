package ru.urfu.teaguide.domain.usecase

import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.repository.DrinkRepository

class GetDrinksUseCase(
    private val repository: DrinkRepository
) {
    suspend operator fun invoke(): List<Drink> {
        return repository.getDrinks()
    }
}