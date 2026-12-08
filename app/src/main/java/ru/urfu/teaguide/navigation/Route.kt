package ru.urfu.teaguide.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed interface Route {
    data object Catalog : Route
    data class DrinkDetails(val drinkId: Int) : Route
    data object Profile : Route
}

data class TopLevelRoute(
    val route: Route,
    val title: String,
    val icon: ImageVector
)

val TOP_LEVEL_ROUTES = listOf(
    TopLevelRoute(
        route = Route.Catalog,
        title = "Каталог",
        icon = Icons.Default.LocalCafe
    ),
    TopLevelRoute(
        route = Route.Profile,
        title = "Профиль",
        icon = Icons.Default.Person
    )
)