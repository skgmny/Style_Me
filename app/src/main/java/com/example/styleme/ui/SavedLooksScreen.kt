package com.example.styleme.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.styleme.R
import com.example.styleme.ui.components.SavedOutfitCard
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.ui.text.style.TextAlign

@Composable
fun SavedLooksScreen(
    modifier: Modifier = Modifier,
    savedOutfitViewModel: SavedOutfitViewModel =
        viewModel(factory = AppViewModelProvider.Factory)
) {
    val outfits by savedOutfitViewModel.savedOutfits.collectAsState()
    var selectedId by remember { mutableStateOf<Int?>(null) }
    val selectedOutfit = outfits.find { it.id == selectedId }
    val padding = dimensionResource(R.dimen.screen_padding)
    val gap = dimensionResource(R.dimen.saved_gallery_spacing)

    Column(
        modifier = modifier.fillMaxSize().padding(padding),
        verticalArrangement = Arrangement.spacedBy(gap)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.guide_height)),
            contentAlignment = Alignment.Center
        ) {
            Text(stringResource(R.string.saved_looks_guide))
        }
        Text(
            text = stringResource(R.string.saved_outfit_count, outfits.size),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        if (selectedOutfit == null) {
            if (outfits.isEmpty()) {
                Text(stringResource(R.string.saved_looks_empty))
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    horizontalArrangement = Arrangement.spacedBy(gap),
                    verticalArrangement = Arrangement.spacedBy(gap)
                ) {
                    items(outfits, key = { it.id }) { outfit ->
                        Card(onClick = { selectedId = outfit.id }) {
                            Column(modifier = Modifier.padding(gap)) {
                                val photos = listOf(
                                    Triple(outfit.topImage, R.string.section_top, R.dimen.clothing_image_size),
                                    Triple(outfit.bottomImage, R.string.section_bottom, R.dimen.bottom_image_height),
                                    Triple(outfit.shoesImage, R.string.section_shoes, R.dimen.shoes_image_height)
                                )

                                photos.forEach { (url, label, heightRes) ->
                                    AsyncImage(
                                        model = url,
                                        contentDescription = stringResource(label),
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier
                                            .align(Alignment.CenterHorizontally)
                                            .fillMaxWidth(if (label == R.string.section_shoes) 0.55f else 1f)
                                            .height(dimensionResource(heightRes) * 0.25f)
                                    )
                                }

                                Text(
                                    text = outfit.name.ifBlank {
                                        stringResource(R.string.unnamed_outfit)
                                    },
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        } else {

            LazyColumn {
                item(key = selectedOutfit.id) {
                    var name by remember(selectedOutfit.name) {
                        mutableStateOf(selectedOutfit.name)
                    }
                    var memo by remember(selectedOutfit.memo) {
                        mutableStateOf(selectedOutfit.memo)
                    }

                    SavedOutfitCard(
                        outfit = selectedOutfit.copy(name = name, memo = memo),
                        onNameChange = { name = it },
                        onMemoChange = { memo = it },
                        onSave = {
                            savedOutfitViewModel.updateOutfit(
                                selectedOutfit.copy(name = name, memo = memo)
                            )
                        },
                        onDelete = {
                            savedOutfitViewModel.deleteOutfit(selectedOutfit)
                            selectedId = null
                        },
                        modifier = Modifier.fillMaxWidth(),
                        initiallyExpanded = true,
                        onCollapse = { selectedId = null }
                    )
                }
            }
        }
    }
}