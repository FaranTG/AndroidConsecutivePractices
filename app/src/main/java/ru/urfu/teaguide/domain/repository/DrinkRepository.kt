package ru.urfu.teaguide.domain.repository

import ru.urfu.teaguide.domain.model.Drink

interface DrinkRepository {
    suspend fun getDrinks(): List<Drink>
    suspend fun getDrinkById(id: Int): Drink?
}