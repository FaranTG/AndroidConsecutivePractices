package ru.urfu.teaguide.presentation.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel
import ru.urfu.teaguide.domain.model.DrinkCategory
import ru.urfu.teaguide.presentation.catalog.components.DrinkCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    onDrinkClick: (Int) -> Unit,
    viewModel: CatalogViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Чай и Кофе",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = viewModel::openFilterDialog) {
                BadgedBox(
                    badge = {
                        if (uiState.hasActiveFilterBadge) {
                            Badge()
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Настройки фильтра"
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = !uiState.isFavoritesOnly,
                    onClick = { viewModel.selectTab(isFavoritesOnly = false) },
                    label = { Text(text = "Все") }
                )
                FilterChip(
                    selected = uiState.isFavoritesOnly,
                    onClick = { viewModel.selectTab(isFavoritesOnly = true) },
                    label = { Text(text = "Избранные") }
                )
            }

            if (uiState.isFavoritesOnly) {
                if (uiState.filteredFavoriteDrinks.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (uiState.favoriteDrinks.isEmpty()) {
                                "В избранном пока пусто.\nНажмите на сердечко на карточке напитка, чтобы сохранить его для доступа без интернета."
                            } else {
                                "В избранном нет напитков выбранной категории."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            top = 8.dp,
                            bottom = 88.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = uiState.filteredFavoriteDrinks,
                            key = { it.id }
                        ) { drink ->
                            DrinkCard(
                                drink = drink,
                                isFavorite = true,
                                onFavoriteClick = { viewModel.onToggleFavorite(drink) },
                                onClick = { onDrinkClick(drink.id) }
                            )
                        }
                    }
                }
            } else {
                when {
                    uiState.isLoading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    uiState.errorMessage != null -> {
                        ErrorBlock(
                            message = uiState.errorMessage!!,
                            onRetry = viewModel::loadDrinks
                        )
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(
                                start = 16.dp,
                                end = 16.dp,
                                top = 8.dp,
                                bottom = 88.dp
                            ),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(
                                items = uiState.filteredDrinks,
                                key = { it.id }
                            ) { drink ->
                                DrinkCard(
                                    drink = drink,
                                    isFavorite = drink.id in uiState.favoriteIds,
                                    onFavoriteClick = { viewModel.onToggleFavorite(drink) },
                                    onClick = { onDrinkClick(drink.id) }
                                )
                            }
                        }
                    }
                }
            }
        }

        if (uiState.isFilterDialogVisible) {
            FilterDialog(
                initialCategory = uiState.selectedCategory,
                onDismiss = viewModel::dismissFilterDialog,
                onApply = viewModel::applyFilter
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FilterDialog(
    initialCategory: DrinkCategory?,
    onDismiss: () -> Unit,
    onApply: (DrinkCategory?) -> Unit
) {
    var draftCategory by remember(initialCategory) { mutableStateOf(initialCategory) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Фильтр напитков",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Выберите категорию:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = draftCategory == null,
                        onClick = { draftCategory = null },
                        label = { Text(text = "Все") }
                    )
                    DrinkCategory.entries.forEach { category ->
                        FilterChip(
                            selected = draftCategory == category,
                            onClick = { draftCategory = category },
                            label = { Text(text = category.title) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = { onApply(draftCategory) }) {
                Text(text = "Сохранить")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = "Отмена")
            }
        }
    )
}

@Composable
private fun ErrorBlock(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Не удалось загрузить каталог",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text(text = "Повторить")
        }
    }
}