package ru.urfu.teaguide.domain.usecase

import ru.urfu.teaguide.domain.model.DrinkCategory
import ru.urfu.teaguide.domain.repository.DrinkRepository

class SaveFilterCategoryUseCase(
    private val repository: DrinkRepository
) {
    suspend operator fun invoke(category: DrinkCategory?) {
        repository.saveSelectedCategory(category)
    }
}