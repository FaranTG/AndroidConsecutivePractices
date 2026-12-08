package ru.urfu.teaguide.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.urfu.teaguide.domain.repository.DrinkRepository

class DrinkDetailsViewModel(
    private val drinkId: Int,
    private val repository: DrinkRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DrinkDetailsUiState(isLoading = true))
    val uiState: StateFlow<DrinkDetailsUiState> = _uiState.asStateFlow()

    init {
        loadDrinkDetails()
    }

    private fun loadDrinkDetails() {
        viewModelScope.launch {
            val drink = repository.getDrinkById(drinkId)
            _uiState.update {
                it.copy(drink = drink, isLoading = false)
            }
        }
    }
}