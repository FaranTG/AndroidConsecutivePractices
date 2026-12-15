package ru.urfu.teaguide.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.urfu.teaguide.domain.model.DrinkCategory
import ru.urfu.teaguide.domain.repository.DrinkRepository

class ObserveFilterCategoryUseCase(
    private val repository: DrinkRepository
) {
    operator fun invoke(): Flow<DrinkCategory?> = repository.observeSelectedCategory()
}