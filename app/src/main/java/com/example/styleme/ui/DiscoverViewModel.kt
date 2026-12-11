package com.example.styleme.ui

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.styleme.data.ClothingRepository
import com.example.styleme.network.ClothingItem
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

sealed interface DiscoverUiState {
    data object Loading : DiscoverUiState
    data class Success(val clothes: List<ClothingItem>) : DiscoverUiState
    data object Error : DiscoverUiState
}

class DiscoverViewModel(
    private val repository: ClothingRepository
) : ViewModel() {
    private val state = mutableStateOf<DiscoverUiState>(DiscoverUiState.Loading)
    val uiState: DiscoverUiState
        get() = state.value

    init {
        loadClothes()
    }

    fun retry() {
        if (uiState == DiscoverUiState.Error) {
            loadClothes()
        }
    }

    private fun loadClothes() {
        state.value = DiscoverUiState.Loading

        viewModelScope.launch {
            state.value = try {
                DiscoverUiState.Success(repository.getClothes())
            } catch (error: CancellationException) {
                throw error
            } catch (_: Exception) {
                DiscoverUiState.Error
            }
        }
    }
}