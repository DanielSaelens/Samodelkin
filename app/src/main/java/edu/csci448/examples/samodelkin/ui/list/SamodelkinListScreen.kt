package edu.csci448.examples.samodelkin.ui.list

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import edu.csci448.examples.samodelkin.ui.list.components.SamodelkinCharacterListItem
import edu.csci448.examples.samodelkin.util.SamodelkinCharacterGenerator

@Composable
fun SamodelkinListScreen(
    modifier: Modifier = Modifier,
    characterList: List<SamodelkinCharacter>,
    onSelectCharacter: (SamodelkinCharacter) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        items(characterList) { character ->
            SamodelkinCharacterListItem(
                character = character,
                onSelectCharacter = onSelectCharacter
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSamodelkinListScreen() {
    val characters: MutableList<SamodelkinCharacter> = mutableListOf()
    repeat(13) {
        characters += SamodelkinCharacterGenerator.generateRandomCharacter()
    }
    SamodelkinListScreen(
        characterList = characters,
        onSelectCharacter = {}
    )
}