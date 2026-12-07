package com.example.styleme.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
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

//기본 프리뷰
@Preview(showBackground = true)
@Composable
fun StyleMeScreenPreview() {
    StyleMeTheme {
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            StyleMeScreen()
        }
    }
}

// 저장한 코디 프리뷰
@Preview(showBackground = true)
@Composable
fun SavedOutfitCardPreview() {
    StyleMeTheme {
        SavedOutfitCard(
            outfit = SavedOutfit(
                topImage = R.drawable.top_04,
                bottomImage = R.drawable.bottom_05,
                shoesImage = R.drawable.shoes_04,
                name = "My Outfit",
                memo = "What a masterpiece!"
            ),
            onNameChange = {},
            onMemoChange = {},
            modifier = Modifier.fillMaxWidth(),
            initiallyExpanded = true
        )
    }
}

//시작//
@Composable
fun StyleMeScreen(
    modifier: Modifier = Modifier
) {


    var topIndex by remember { mutableStateOf(0) }

    var bottomIndex by remember { mutableStateOf(0) }

    var shoesIndex by remember { mutableStateOf(0) }

    val savedOutfits = remember {
        mutableStateListOf<SavedOutfit>()
    }

    Column( //전체를 세로로 배체
        modifier = modifier.fillMaxSize()
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer)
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


        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(
                dimensionResource(R.dimen.screen_padding)
            ),
            verticalArrangement = Arrangement.spacedBy(
                dimensionResource(R.dimen.section_spacing)
            )
        ) {
            //안내문구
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

            //상의 (상하의신발 다 똑같음)
            item {
                ClothesSelector(
                    title = stringResource(R.string.section_top),
                    imageRes = topImages[topIndex],
                    imageHeight = dimensionResource(R.dimen.clothing_image_size),
                    onPrevious = {
                        topIndex =
                            if (topIndex == 0) topImages.lastIndex
                            else topIndex - 1
                    },
                    onNext = {
                        topIndex =
                            if (topIndex == topImages.lastIndex) 0
                            else topIndex + 1
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            //하의
            item {
                ClothesSelector(
                    title = stringResource(R.string.section_bottom),
                    imageRes = bottomImages[bottomIndex],
                    imageHeight = dimensionResource(R.dimen.bottom_image_height),
                    onPrevious = {
                        bottomIndex =
                            if (bottomIndex == 0) bottomImages.lastIndex
                            else bottomIndex - 1
                    },
                    onNext = {
                        bottomIndex =
                            if (bottomIndex == bottomImages.lastIndex) 0
                            else bottomIndex + 1
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            //신발
            item {
                ClothesSelector(
                    title = stringResource(R.string.section_shoes),
                    imageRes = shoesImages[shoesIndex],
                    imageHeight = dimensionResource(R.dimen.shoes_image_height),
                    onPrevious = {
                        shoesIndex =
                            if (shoesIndex == 0) shoesImages.lastIndex
                            else shoesIndex - 1
                    },
                    onNext = {
                        shoesIndex =
                            if (shoesIndex == shoesImages.lastIndex) 0
                            else shoesIndex + 1
                    },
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

                        savedOutfits.add(outfit)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = stringResource(R.string.save_outfit))
                }
            }

            // 저장한 코디 개수
            item {
                Text(
                    text = stringResource(
                        R.string.saved_outfit_count,
                        savedOutfits.size
                    )
                )
            }

            itemsIndexed(savedOutfits) { index, outfit ->
                SavedOutfitCard(
                    outfit = outfit,
                    onNameChange = { newName ->
                        savedOutfits[index] = savedOutfits[index].copy(
                            name = newName
                        )
                    },
                    onMemoChange = { newText ->
                        savedOutfits[index] = savedOutfits[index].copy(
                            memo = newText
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
