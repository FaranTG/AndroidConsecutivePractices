package ru.urfu.teaguide.presentation.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.urfu.teaguide.domain.model.DrinkCategory
import ru.urfu.teaguide.domain.usecase.GetDrinksUseCase

class CatalogViewModel(
    private val getDrinksUseCase: GetDrinksUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatalogUiState(isLoading = true))
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    init {
        loadDrinks()
    }

    fun loadDrinks() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val drinks = getDrinksUseCase()
                _uiState.update { state ->
                    state.copy(
                        drinks = drinks,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                val userMessage = when (e) {
                    is java.net.UnknownHostException -> "Нет подключения к интернету. Проверьте сеть и попробуйте снова."
                    is java.net.SocketTimeoutException -> "Сервер не отвечает. Превышено время ожидания."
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

    fun selectCategory(category: DrinkCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }
}