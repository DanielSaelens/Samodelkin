package edu.csci448.examples.samodelkin.ui.common

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Composable
fun HeaderText(
    modifier: Modifier = Modifier,
    text: String,
    fontSize: TextUnit = 20.sp
) {
    Text(
        modifier = modifier,
        text = text,
        fontSize = fontSize
    )
}