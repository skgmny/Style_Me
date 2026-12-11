package com.example.styleme.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import coil.compose.AsyncImage
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.styleme.R
import com.example.styleme.data.SavedOutfit
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton

@Composable
fun SavedOutfitCard(
    outfit: SavedOutfit,
    onNameChange: (String) -> Unit,
    onMemoChange: (String) -> Unit,
    onSave: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
    initiallyExpanded: Boolean = false,
    onCollapse: () -> Unit = {}
) {
    var expanded by remember {
        mutableStateOf(initiallyExpanded)
    }

    Card(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(
                dimensionResource(R.dimen.screen_padding)
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(
                dimensionResource(R.dimen.section_spacing)
            )
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (outfit.name.isEmpty()) {
                        stringResource(R.string.unnamed_outfit)
                    } else {
                        outfit.name
                    },
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyLarge
                )

                IconButton(
                    onClick = {
                        expanded = !expanded
                        if (!expanded) onCollapse()
                    }
                ) {
                    Icon(
                        imageVector = if (expanded) {
                            Icons.Filled.ExpandLess
                        } else {
                            Icons.Filled.ExpandMore
                        },
                        contentDescription = stringResource(
                            if (expanded) {
                                R.string.collapse_outfit
                            } else {
                                R.string.expand_outfit
                            }
                        )
                    )
                }
            }
            if (expanded) {
                TextField(
                    value = outfit.name,
                    onValueChange = onNameChange,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.outfit_name_label),
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    },
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        textAlign = TextAlign.Center
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .align(Alignment.CenterHorizontally),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AsyncImage(
                        model = outfit.topImage,
                        contentDescription = stringResource(R.string.section_top),
                        alignment = Alignment.TopCenter,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(
                                dimensionResource(R.dimen.saved_top_height)
                            )
                    )
                    AsyncImage(
                        model = outfit.bottomImage,
                        contentDescription = stringResource(R.string.section_bottom),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(dimensionResource(R.dimen.saved_bottom_height))
                    )

                    AsyncImage(
                        model = outfit.shoesImage,
                        contentDescription = stringResource(R.string.section_shoes),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(dimensionResource(R.dimen.saved_shoes_height))
                    )


                }

                TextField(
                    value = outfit.memo,
                    onValueChange = onMemoChange,
                    label = { Text(stringResource(R.string.memo_label)) },
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(onClick = onDelete) {
                        Text(stringResource(R.string.delete_outfit))
                    }
                    Button(onClick = onSave) {
                        Text(stringResource(R.string.save_outfit_changes))
                    }
                }
            }
        }
    }
}