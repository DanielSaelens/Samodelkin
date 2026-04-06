package edu.csci448.examples.samodelkin.ui.common

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LabelText(
    modifier: Modifier = Modifier,
    text: String,
    fontSize: TextUnit = 14.sp
) {
    Text(
        modifier = modifier.padding(2.dp),
        text = text,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        fontSize = fontSize
    )
}

@Preview
@Composable
private fun PreviewLabelText() {
    LabelText(text = "Samodelkin", fontSize = 18.sp)
}