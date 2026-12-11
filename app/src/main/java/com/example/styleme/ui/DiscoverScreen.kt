package com.example.styleme.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.styleme.R
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.material3.MaterialTheme
import com.example.styleme.network.ClothingItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.text.style.TextAlign

@Composable
fun DiscoverScreen(
    modifier: Modifier = Modifier,
    discoverViewModel: DiscoverViewModel = viewModel(
        factory = AppViewModelProvider.Factory
    )
) {
    Column(
        modifier = modifier.padding(dimensionResource(R.dimen.screen_padding))
    ) {
//        Text(stringResource(R.string.discover_title))

        Text(
            text = stringResource(R.string.discover_guide),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        when (val state = discoverViewModel.uiState) {
            DiscoverUiState.Loading -> CircularProgressIndicator()

            is DiscoverUiState.Success -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(
                        dimensionResource(R.dimen.screen_padding)
                    )
                ) {
                    item {
                        ClothingSection(
                            title = stringResource(R.string.section_top),
                            clothes = state.clothes.filter { it.category == "top" }
                        )
                    }
                    item {
                        ClothingSection(
                            title = stringResource(R.string.section_bottom),
                            clothes = state.clothes.filter { it.category == "bottom" },
                            showDivider = true
                        )
                    }
                    item {
                        ClothingSection(
                            title = stringResource(R.string.section_shoes),
                            clothes = state.clothes.filter { it.category == "shoes" },
                            showDivider = true
                        )
                    }
                }
            }

            DiscoverUiState.Error -> {
                Text(stringResource(R.string.discover_load_error))
                Button(onClick = discoverViewModel::retry) {
                    Text(stringResource(R.string.retry))
                }
            }
        }
    }
}

@Composable
private fun ClothingSection(
    title: String,
    clothes: List<ClothingItem>,
    showDivider: Boolean = false
) {
    val spacing = dimensionResource(R.dimen.discover_item_spacing)
    val itemSize = dimensionResource(R.dimen.discover_item_size)

    Column(verticalArrangement = Arrangement.spacedBy(spacing)) {
        if (showDivider) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
        Text(title, style = MaterialTheme.typography.titleLarge)

        LazyHorizontalGrid(
            rows = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.discover_section_height)),
            horizontalArrangement = Arrangement.spacedBy(spacing),
            verticalArrangement = Arrangement.spacedBy(spacing)
        ) {
            items(clothes, key = { it.id }) { item ->
                Column(modifier = Modifier.width(itemSize)) {
                    AsyncImage(
                        model = item.imageUrl,
                        contentDescription = item.name,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                    )
                    Text(item.name)
                }
            }
        }
    }
}