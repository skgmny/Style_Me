package com.example.styleme.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.styleme.data.SavedOutfit
import com.example.styleme.data.SavedOutfitRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class SavedOutfitViewModel(
    private val repository: SavedOutfitRepository
) : ViewModel() {
    var topIndex by mutableIntStateOf(0)
        private set
    var bottomIndex by mutableIntStateOf(0)
        private set
    var shoesIndex by mutableIntStateOf(0)
        private set

    fun moveTop(step: Int, size: Int) {
        topIndex = moveIndex(topIndex, step, size)
    }

    fun moveBottom(step: Int, size: Int) {
        bottomIndex = moveIndex(bottomIndex, step, size)
    }

    fun moveShoes(step: Int, size: Int) {
        shoesIndex = moveIndex(shoesIndex, step, size)
    }

    private fun moveIndex(current: Int, step: Int, size: Int): Int {
        val validIndex = current.coerceIn(0, size - 1)
        return (validIndex + step + size) % size
    }

    val savedOutfits = repository.getAllOutfits().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    fun saveOutfit(outfit: SavedOutfit) {
        viewModelScope.launch {
            repository.insert(outfit)
        }
    }

    fun updateOutfit(outfit: SavedOutfit) {
        viewModelScope.launch {
            repository.update(outfit)
        }
    }

    fun deleteOutfit(outfit: SavedOutfit) {
        viewModelScope.launch {
            repository.delete(outfit)
        }
    }


}