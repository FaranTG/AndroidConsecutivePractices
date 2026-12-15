package ru.urfu.teaguide.presentation.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.urfu.teaguide.data.cache.FilterBadgeCache
import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.model.DrinkCategory
import ru.urfu.teaguide.domain.usecase.GetDrinksUseCase
import ru.urfu.teaguide.domain.usecase.ObserveFavoriteDrinksUseCase
import ru.urfu.teaguide.domain.usecase.ObserveFilterCategoryUseCase
import ru.urfu.teaguide.domain.usecase.SaveFilterCategoryUseCase
import ru.urfu.teaguide.domain.usecase.ToggleFavoriteDrinkUseCase
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class CatalogViewModel(
    private val getDrinksUseCase: GetDrinksUseCase,
    private val observeFilterCategoryUseCase: ObserveFilterCategoryUseCase,
    private val saveFilterCategoryUseCase: SaveFilterCategoryUseCase,
    private val observeFavoriteDrinksUseCase: ObserveFavoriteDrinksUseCase,
    private val toggleFavoriteDrinkUseCase: ToggleFavoriteDrinkUseCase,
    private val filterBadgeCache: FilterBadgeCache
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatalogUiState(isLoading = true))
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    init {
        observeSavedFilter()
        observeBadgeCache()
        observeFavorites()
        loadDrinks()
    }

    private fun observeSavedFilter() {
        viewModelScope.launch {
            observeFilterCategoryUseCase().collect { savedCategory ->
                filterBadgeCache.updateFilterState(savedCategory != null)
                _uiState.update { state ->
                    state.copy(
                        selectedCategory = savedCategory,
                        filteredDrinks = filterDrinks(state.drinks, savedCategory),
                        filteredFavoriteDrinks = filterDrinks(state.favoriteDrinks, savedCategory)
                    )
                }
            }
        }
    }

    private fun observeBadgeCache() {
        viewModelScope.launch {
            filterBadgeCache.hasActiveFilters.collect { hasBadge ->
                _uiState.update { it.copy(hasActiveFilterBadge = hasBadge) }
            }
        }
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            observeFavoriteDrinksUseCase().collect { favorites ->
                _uiState.update { state ->
                    state.copy(
                        favoriteDrinks = favorites,
                        filteredFavoriteDrinks = filterDrinks(favorites, state.selectedCategory),
                        favoriteIds = favorites.map { it.id }.toSet()
                    )
                }
            }
        }
    }

    fun loadDrinks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val drinks = getDrinksUseCase()
                _uiState.update { state ->
                    state.copy(
                        drinks = drinks,
                        filteredDrinks = filterDrinks(drinks, state.selectedCategory),
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                val userMessage = when (e) {
                    is UnknownHostException -> "Нет подключения к интернету. Проверьте сеть и попробуйте снова."
                    is SocketTimeoutException -> "Сервер не отвечает. Превышено время ожидания."
                    else -> "Не удалось загрузить данные. Попробуйте позже."
                }
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        errorMessage = userMessage
                    )
                }
            }
        }
    }

    fun selectTab(isFavoritesOnly: Boolean) {
        _uiState.update { it.copy(isFavoritesOnly = isFavoritesOnly) }
    }

    fun openFilterDialog() {
        _uiState.update { it.copy(isFilterDialogVisible = true) }
    }

    fun dismissFilterDialog() {
        _uiState.update { it.copy(isFilterDialogVisible = false) }
    }

    fun applyFilter(category: DrinkCategory?) {
        viewModelScope.launch {
            saveFilterCategoryUseCase(category)
            filterBadgeCache.updateFilterState(category != null)
            _uiState.update { state ->
                state.copy(
                    selectedCategory = category,
                    filteredDrinks = filterDrinks(state.drinks, category),
                    filteredFavoriteDrinks = filterDrinks(state.favoriteDrinks, category),
                    isFilterDialogVisible = false
                )
            }
        }
    }

    fun onToggleFavorite(drink: Drink) {
        viewModelScope.launch {
            toggleFavoriteDrinkUseCase(drink)
        }
    }

    private fun filterDrinks(drinks: List<Drink>, category: DrinkCategory?): List<Drink> {
        return if (category == null) {
            drinks
        } else {
            drinks.filter { it.category == category }
        }
    }
}