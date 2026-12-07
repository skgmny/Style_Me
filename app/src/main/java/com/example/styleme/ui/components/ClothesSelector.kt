package com.example.styleme.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import com.example.styleme.R

@Composable
fun ClothesSelector(
    title: String,
    imageRes: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    imageHeight: Dp,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(onClick = onPrevious) {
            Text(text = stringResource(R.string.previous))
        }

        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(imageRes),
                contentDescription = title,
                alignment = Alignment.Center,
                modifier = Modifier

                    .fillMaxWidth(
                        if (title == stringResource(R.string.section_shoes)) 0.55f
                        else 1f
                    )
                    .height(imageHeight)
            )

        }

        Button(onClick = onNext) {
            Text(text = stringResource(R.string.next))
        }
    }
}

