package ru.urfu.teaguide.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.urfu.teaguide.domain.usecase.GetDrinkByIdUseCase
import ru.urfu.teaguide.domain.usecase.ObserveFavoriteDrinksUseCase
import ru.urfu.teaguide.domain.usecase.ToggleFavoriteDrinkUseCase
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class DrinkDetailsViewModel(
    private val drinkId: Int,
    private val getDrinkByIdUseCase: GetDrinkByIdUseCase,
    private val observeFavoriteDrinksUseCase: ObserveFavoriteDrinksUseCase,
    private val toggleFavoriteDrinkUseCase: ToggleFavoriteDrinkUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(DrinkDetailsUiState(isLoading = true))
    val uiState: StateFlow<DrinkDetailsUiState> = _uiState.asStateFlow()

    init {
        observeFavoriteStatus()
        loadDrinkDetails()
    }

    private fun observeFavoriteStatus() {
        viewModelScope.launch {
            observeFavoriteDrinksUseCase().collect { favorites ->
                val isFav = favorites.any { it.id == drinkId }
                _uiState.update { it.copy(isFavorite = isFav) }
            }
        }
    }

    fun loadDrinkDetails() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val drink = getDrinkByIdUseCase(drinkId)
                _uiState.update {
                    it.copy(drink = drink, isLoading = false)
                }
            } catch (e: Exception) {
                val userMessage = when (e) {
                    is UnknownHostException -> "Нет подключения к интернету. Проверьте сеть и попробуйте снова."
                    is SocketTimeoutException -> "Сервер не отвечает. Превышено время ожидания."
                    else -> "Не удалось загрузить описание напитка."
                }
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = userMessage
                    )
                }
            }
        }
    }

    fun onToggleFavorite() {
        val currentDrink = _uiState.value.drink ?: return
        viewModelScope.launch {
            toggleFavoriteDrinkUseCase(currentDrink)
        }
    }
}