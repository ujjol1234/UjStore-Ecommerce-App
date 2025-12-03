package com.Uj.UjStore.main.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Uj.UjStore.data.ShoesRepository
import com.Uj.UjStore.main.common.UiState
import com.Uj.UjStore.model.OrderShoes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: ShoesRepository
) : ViewModel() {
    private val _uiState: MutableStateFlow<UiState<List<OrderShoes>>> = MutableStateFlow(UiState.Loading)
    val uiState: StateFlow<UiState<List<OrderShoes>>>
        get() = _uiState

    fun getAllRewards() {
        viewModelScope.launch {
            repository.getAllRewards()
                .catch {
                    _uiState.value = UiState.Error(it.message.toString())
                }
                .collect { orderRewards ->
                    _uiState.value = UiState.Success(orderRewards)
                }
        }
    }
}