package ru.urfu.teaguide.data.mapper

import ru.urfu.teaguide.data.remote.dto.FirestoreDocumentDto
import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.model.DrinkCategory

fun FirestoreDocumentDto.toDomain(): Drink? {
    val docFields = fields ?: return null
    val parsedId = name.substringAfterLast("/").toIntOrNull() ?: return null

    val category = when (docFields.category?.stringValue?.uppercase()) {
        "COFFEE" -> DrinkCategory.COFFEE
        else -> DrinkCategory.TEA
    }

    val ingredientsList = docFields.ingredients?.arrayValue?.values
        ?.map { it.stringValue }
        ?.filter { it.isNotBlank() }
        ?: emptyList()

    return Drink(
        id = parsedId,
        name = docFields.name?.stringValue.orEmpty(),
        category = category,
        shortDescription = docFields.shortDescription?.stringValue.orEmpty(),
        fullDescription = docFields.fullDescription?.stringValue.orEmpty(),
        brewingTemp = docFields.brewingTemp?.stringValue.orEmpty(),
        brewingTime = docFields.brewingTime?.stringValue.orEmpty(),
        ingredients = ingredientsList,
        imageUrl = docFields.imageUrl?.stringValue.orEmpty()
    )
}