package com.example.styleme.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.styleme.R

@Composable
fun StyleMeApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val catalogViewModel: DiscoverViewModel =
        viewModel(factory = AppViewModelProvider.Factory)
    val savedOutfitViewModel: SavedOutfitViewModel =
        viewModel(factory = AppViewModelProvider.Factory)

    val destinations = listOf(
        "discover" to R.string.discover_title,
        "style" to R.string.style_tab,
        "saved" to R.string.saved_looks
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { StyleMeHeader() },
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding()
            ) {
                destinations.forEach { (route, label) ->
                    TextButton(
                        modifier = Modifier.weight(1f),
                        onClick = {
                            navController.navigate(route) {
                                popUpTo("style") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    ) {
                        Text(
                            text = stringResource(label),
                            fontWeight = if (currentRoute == route) {
                                FontWeight.Bold
                            } else {
                                FontWeight.Normal
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "style",
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {
            composable("discover") {
                DiscoverScreen(discoverViewModel = catalogViewModel)
            }

            composable("style") {
                when (val state = catalogViewModel.uiState) {
                    is DiscoverUiState.Success -> StyleMeScreen(
                        clothes = state.clothes,
                        savedOutfitViewModel = savedOutfitViewModel
                    )

                    else -> DiscoverScreen(
                        discoverViewModel = catalogViewModel
                    )
                }
            }

            composable("saved") {
                SavedLooksScreen(savedOutfitViewModel = savedOutfitViewModel)
            }
        }
    }
}

@Composable
private fun StyleMeHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primaryContainer)
            .statusBarsPadding()
            .padding(
                dimensionResource(R.dimen.screen_padding)
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.logo_spacing)
        )
    ) {
        Image(
            painter = painterResource(R.drawable.logo_style_me),
            contentDescription = null,
            modifier = Modifier.size(
                dimensionResource(R.dimen.logo_icon_size)
            )
        )

        Text(
            text = stringResource(R.string.style_me_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
