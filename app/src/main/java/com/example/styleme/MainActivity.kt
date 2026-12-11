package com.example.styleme


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.styleme.ui.StyleMeScreen
import com.example.styleme.ui.theme.StyleMeTheme
import com.example.styleme.ui.DiscoverScreen

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.styleme.ui.AppViewModelProvider
import com.example.styleme.ui.DiscoverUiState
import com.example.styleme.ui.DiscoverViewModel
import com.example.styleme.ui.SavedLooksScreen
import com.example.styleme.ui.StyleMeApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            setContent {
                StyleMeTheme {
                    StyleMeApp()
                }
            }
        }
    }
}

