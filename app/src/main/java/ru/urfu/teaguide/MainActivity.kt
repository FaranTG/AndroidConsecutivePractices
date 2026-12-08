package ru.urfu.teaguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import ru.urfu.teaguide.navigation.BottomNavBar
import ru.urfu.teaguide.navigation.Route
import ru.urfu.teaguide.navigation.TopLevelBackStack
import ru.urfu.teaguide.presentation.catalog.CatalogScreen
import ru.urfu.teaguide.presentation.details.DrinkDetailsScreen
import ru.urfu.teaguide.presentation.profile.ProfileScreen
import ru.urfu.teaguide.ui.theme.TeaGuideTheme
import androidx.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication
import ru.urfu.teaguide.di.mainModule
import androidx.compose.foundation.layout.WindowInsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TeaGuideTheme {
                MainAppContent()
            }
        }
    }
}

@Composable
private fun MainAppContent() {
    val topLevelBackStack = remember { TopLevelBackStack<Route>(Route.Catalog) }
    val currentRoute = topLevelBackStack.backStack.lastOrNull()
    val showBottomBar = currentRoute is Route.Catalog || currentRoute is Route.Profile

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    currentTopLevelRoute = topLevelBackStack.topLevelKey,
                    onSelectRoute = { route -> topLevelBackStack.addTopLevel(route) }
                )
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = topLevelBackStack.backStack,
            onBack = { topLevelBackStack.removeLast() },
            modifier = Modifier.padding(innerPadding),
            entryProvider = entryProvider {
                entry<Route.Catalog> {
                    CatalogScreen(
                        onDrinkClick = { drinkId ->
                            topLevelBackStack.add(Route.DrinkDetails(drinkId))
                        }
                    )
                }

                entry<Route.DrinkDetails> { route ->
                    DrinkDetailsScreen(
                        drinkId = route.drinkId,
                        onBackClick = { topLevelBackStack.removeLast() }
                    )
                }

                entry<Route.Profile> {
                    ProfileScreen()
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MainAppPreview() {
    KoinApplication(application = {
        modules(mainModule)
    }) {
        TeaGuideTheme {
            MainAppContent()
        }
    }
}