package com.example.styleme.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.styleme.R
import com.example.styleme.data.SavedOutfit
import com.example.styleme.data.bottomImages
import com.example.styleme.data.shoesImages
import com.example.styleme.data.topImages
import com.example.styleme.ui.components.ClothesSelector
import com.example.styleme.ui.components.SavedOutfitCard
import com.example.styleme.ui.theme.StyleMeTheme
import com.example.styleme.network.ClothingItem

import androidx.lifecycle.viewmodel.compose.viewModel

//기본 프리뷰
//@Preview(showBackground = true)
//@Composable
//fun StyleMeScreenPreview() {
//    StyleMeTheme {
//        Surface(
//            modifier = Modifier.fillMaxSize()
//        ) {
//            StyleMeScreen()
//        }
//    }
//}

//@Preview(showBackground = true)
//@Composable
//fun SavedOutfitCardPreview() {
//    StyleMeTheme {
//        SavedOutfitCard(
//            outfit = SavedOutfit(
//                topImage = R.drawable.top_04,
//                bottomImage = R.drawable.bottom_05,
//                shoesImage = R.drawable.shoes_04,
//                name = "My Outfit",
//                memo = "What a masterpiece!"
//            ),
//            onNameChange = {},
//            onMemoChange = {},
//            modifier = Modifier.fillMaxWidth(),
//            initiallyExpanded = true
//        )
//    }
//}

@Composable
fun StyleMeScreen(
    clothes: List<ClothingItem>,
    modifier: Modifier = Modifier,
    savedOutfitViewModel: SavedOutfitViewModel = viewModel(
        factory = AppViewModelProvider.Factory
    )
) {
    val topImages = clothes.filter { it.category == "top" }.map { it.imageUrl }
    val bottomImages = clothes.filter { it.category == "bottom" }.map { it.imageUrl }
    val shoesImages = clothes.filter { it.category == "shoes" }.map { it.imageUrl }

    if (topImages.isEmpty() || bottomImages.isEmpty() || shoesImages.isEmpty()) {
        return
    }

    val topIndex = savedOutfitViewModel.topIndex.coerceIn(0, topImages.lastIndex)
    val bottomIndex = savedOutfitViewModel.bottomIndex.coerceIn(0, bottomImages.lastIndex)
    val shoesIndex = savedOutfitViewModel.shoesIndex.coerceIn(0, shoesImages.lastIndex)

    Column(
        modifier = modifier.fillMaxSize()
    ) {

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(
                dimensionResource(R.dimen.screen_padding)
            ),
            verticalArrangement = Arrangement.spacedBy(
                dimensionResource(R.dimen.section_spacing)
            )
        ) {

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(
                            dimensionResource(R.dimen.guide_height)
                        ),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Text(
                        text = stringResource(R.string.outfit_guide),
                        textAlign = TextAlign.Center
                    )
                }
            }


            item {
                ClothesSelector(
                    title = stringResource(R.string.section_top),
                    imageUrl = topImages[topIndex],
                    imageHeight = dimensionResource(R.dimen.clothing_image_size),
                    onPrevious = { savedOutfitViewModel.moveTop(-1, topImages.size) },
                    onNext = { savedOutfitViewModel.moveTop(1, topImages.size) },
                    modifier = Modifier.fillMaxWidth()
                )
            }


            item {
                ClothesSelector(
                    title = stringResource(R.string.section_bottom),
                    imageUrl = bottomImages[bottomIndex],
                    imageHeight = dimensionResource(R.dimen.bottom_image_height),
                    onPrevious = { savedOutfitViewModel.moveBottom(-1, bottomImages.size) },
                    onNext = { savedOutfitViewModel.moveBottom(1, bottomImages.size) },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            //신발
            item {
                ClothesSelector(
                    title = stringResource(R.string.section_shoes),
                    imageUrl = shoesImages[shoesIndex],
                    imageHeight = dimensionResource(R.dimen.shoes_image_height),
                    onPrevious = { savedOutfitViewModel.moveShoes(-1, shoesImages.size) },
                    onNext = { savedOutfitViewModel.moveShoes(1, shoesImages.size) },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            //저장 버튼
            item {
                Button(
                    onClick = {
                        val outfit = SavedOutfit(
                            topImage = topImages[topIndex],
                            bottomImage = bottomImages[bottomIndex],
                            shoesImage = shoesImages[shoesIndex],
                        )

                        savedOutfitViewModel.saveOutfit(outfit)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = stringResource(R.string.save_outfit))
                }
            }

        }
    }
}
