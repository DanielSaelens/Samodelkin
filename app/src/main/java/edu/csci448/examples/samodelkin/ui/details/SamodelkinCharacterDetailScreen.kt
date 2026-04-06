package edu.csci448.examples.samodelkin.ui.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import edu.csci448.examples.samodelkin.ui.common.SamodelkinCharacterDisplay
import edu.csci448.examples.samodelkin.util.SamodelkinCharacterGenerator

@Composable
fun SamodelkinCharacterDetailScreen(
    modifier: Modifier = Modifier,
    character: SamodelkinCharacter
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        SamodelkinCharacterDisplay(character = character)
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSamodelkinDetailScreen() {
    val context = LocalContext.current
    val character = SamodelkinCharacterGenerator.generateRandomCharacter(context)
    SamodelkinCharacterDetailScreen(character = character)
}

@Preview(showBackground = true, device = "spec:parent=pixel_5,orientation=landscape")
@Composable
private fun PreviewSamodelkinDetailScreenLandscape() {
    val context = LocalContext.current
    val character = SamodelkinCharacterGenerator.generateRandomCharacter(context)
    SamodelkinCharacterDetailScreen(character = character)
}