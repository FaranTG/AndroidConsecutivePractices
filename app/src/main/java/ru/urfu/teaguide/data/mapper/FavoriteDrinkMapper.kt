package ru.urfu.teaguide.data.mapper

import ru.urfu.teaguide.data.local.db.FavoriteDrinkEntity
import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.model.DrinkCategory

private const val INGREDIENTS_DELIMITER = "|||"

fun Drink.toEntity(): FavoriteDrinkEntity {
    return FavoriteDrinkEntity(
        id = id,
        name = name,
        categoryName = category.name,
        shortDescription = shortDescription,
        fullDescription = fullDescription,
        brewingTemp = brewingTemp,
        brewingTime = brewingTime,
        ingredientsSerialized = ingredients.joinToString(INGREDIENTS_DELIMITER),
        imageUrl = imageUrl
    )
}

fun FavoriteDrinkEntity.toDomain(): Drink {
    val category = when (categoryName) {
        DrinkCategory.COFFEE.name -> DrinkCategory.COFFEE
        else -> DrinkCategory.TEA
    }
    val ingredientsList = if (ingredientsSerialized.isBlank()) {
        emptyList()
    } else {
        ingredientsSerialized.split(INGREDIENTS_DELIMITER)
    }

    return Drink(
        id = id,
        name = name,
        category = category,
        shortDescription = shortDescription,
        fullDescription = fullDescription,
        brewingTemp = brewingTemp,
        brewingTime = brewingTime,
        ingredients = ingredientsList,
        imageUrl = imageUrl
    )
}