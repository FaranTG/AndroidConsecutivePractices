package ru.urfu.teaguide.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BottomNavBar(
    currentTopLevelRoute: Route,
    onSelectRoute: (Route) -> Unit
) {
    NavigationBar {
        TOP_LEVEL_ROUTES.forEach { item ->
            val selected = currentTopLevelRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = { onSelectRoute(item.route) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title
                    )
                },
                label = {
                    Text(text = item.title)
                }
            )
        }
    }
}