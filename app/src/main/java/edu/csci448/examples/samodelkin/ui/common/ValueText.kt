package edu.csci448.examples.samodelkin.ui.common

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ValueText(
    modifier: Modifier = Modifier,
    text: String,
    fontSize: TextUnit = 14.sp,
    textAlign: TextAlign = TextAlign.Start
) {
    Text(
        modifier = modifier
            .padding(2.dp),
        text = text,
        fontSize = fontSize,
        textAlign = textAlign
    )
}

@Preview
@Composable
private fun PreviewValueText() {
    ValueText(
        text = "Samodelkin"
    )
}