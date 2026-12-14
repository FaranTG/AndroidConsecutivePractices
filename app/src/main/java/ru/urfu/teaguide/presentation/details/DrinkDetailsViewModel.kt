package ru.urfu.teaguide.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.urfu.teaguide.domain.usecase.GetDrinkByIdUseCase

class DrinkDetailsViewModel(
    private val drinkId: Int,
    private val getDrinkByIdUseCase: GetDrinkByIdUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(DrinkDetailsUiState(isLoading = true))
    val uiState: StateFlow<DrinkDetailsUiState> = _uiState.asStateFlow()

    init {
        loadDrinkDetails()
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
                    is java.net.UnknownHostException -> "Нет подключения к интернету. Проверьте сеть и попробуйте снова."
                    is java.net.SocketTimeoutException -> "Сервер не отвечает. Превышено время ожидания."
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
}