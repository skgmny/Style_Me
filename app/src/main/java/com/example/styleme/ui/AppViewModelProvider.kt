package com.example.styleme.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.styleme.StyleMeApplication

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            val app = this[AndroidViewModelFactory.APPLICATION_KEY] as StyleMeApplication
            DiscoverViewModel(app.container.clothingRepository)
        }
        initializer {
            val app = this[AndroidViewModelFactory.APPLICATION_KEY] as StyleMeApplication
            SavedOutfitViewModel(app.container.savedOutfitRepository)
        }
    }

}