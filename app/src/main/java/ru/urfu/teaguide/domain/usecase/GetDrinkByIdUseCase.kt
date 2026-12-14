package ru.urfu.teaguide.domain.usecase

import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.repository.DrinkRepository

class GetDrinkByIdUseCase(
    private val repository: DrinkRepository
) {
    suspend operator fun invoke(id: Int): Drink? {
        return repository.getDrinkById(id)
    }
}