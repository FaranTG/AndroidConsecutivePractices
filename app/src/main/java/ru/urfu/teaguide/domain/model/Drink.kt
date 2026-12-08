package ru.urfu.teaguide.domain.model

enum class DrinkCategory(val title: String) {
    TEA("Чай"),
    COFFEE("Кофе")
}

data class Drink(
    val id: Int,
    val name: String,
    val category: DrinkCategory,
    val shortDescription: String,
    val fullDescription: String,
    val brewingTemp: String,
    val brewingTime: String,
    val ingredients: List<String>,
    val imageUrl: String
)