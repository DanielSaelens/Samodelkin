package edu.csci448.examples.samodelkin.ui.common

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun SamodelkinCharacterAttributeDisplay(
    modifier: Modifier = Modifier,
    attributeName: String,
    attributeValue: String
) {
    Column(
        modifier = modifier
    ) {
        SectionHeader(headerText = attributeName)
        ValueText(text = attributeValue)
    }
}

@Preview
@Composable
private fun PreviewSamodelkinCharacterAttributeDisplay() {
    SamodelkinCharacterAttributeDisplay(
        attributeName = "Elemental",
        attributeValue = "Water"
    )
}
