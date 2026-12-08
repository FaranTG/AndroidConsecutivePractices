package ru.urfu.teaguide.presentation.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.urfu.teaguide.domain.model.DrinkCategory
import ru.urfu.teaguide.domain.repository.DrinkRepository

class CatalogViewModel(
    private val repository: DrinkRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatalogUiState(isLoading = true))
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    init {
        loadDrinks()
    }

    private fun loadDrinks() {
        viewModelScope.launch {
            val drinks = repository.getDrinks()
            _uiState.update { state ->
                state.copy(
                    drinks = drinks,
                    isLoading = false
                )
            }
        }
    }

    fun selectCategory(category: DrinkCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }
}