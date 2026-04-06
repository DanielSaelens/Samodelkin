package edu.csci448.examples.samodelkin.ui.newcharacter

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.csci448.examples.samodelkin.R
import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import edu.csci448.examples.samodelkin.ui.common.SamodelkinButton
import edu.csci448.examples.samodelkin.ui.common.SamodelkinCharacterDisplay
import edu.csci448.examples.samodelkin.util.SamodelkinCharacterGenerator

@Composable
fun NewCharacterScreen(
    modifier: Modifier = Modifier,
    loading: Boolean = false,
    character: SamodelkinCharacter? = null,
    onGenerateRandomCharacter: () -> Unit,
    apiButtonIsEnabled: Boolean,
    onRequestApiCharacter: () -> Unit,
    onSaveCharacter: (SamodelkinCharacter) -> Unit
) {
    when(LocalConfiguration.current.orientation) {
        Configuration.ORIENTATION_LANDSCAPE -> {
            Row(
                modifier = modifier
                    .fillMaxSize()
                    .padding(8.dp)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(0.85f)
                ) {
                    if(loading) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .weight(0.85f),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.width(64.dp),
                                color = MaterialTheme.colorScheme.secondary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            )
                        }
                    }
                    else if(character != null) {
                        SamodelkinCharacterDisplay(character = character)
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(id = R.string.error_loading_character_label),
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 32.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(
                    modifier = Modifier.weight(0.15f)
                ) {
                    SamodelkinButton(
                        text = stringResource(id = R.string.generate_new_random_label),
                        onClick = onGenerateRandomCharacter
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    SamodelkinButton(
                        text = stringResource(id = R.string.api_label),
                        enabled = apiButtonIsEnabled,
                        onClick = onRequestApiCharacter
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    SamodelkinButton(
                        text = stringResource(id = R.string.save_to_codex_label),
                        enabled = (!loading && character != null),                  // disable button if character is null
                        onClick = { onSaveCharacter( character!! ) }                // button is only enabled when not null
                    )
                }
            }
        }
        else -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(8.dp)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.8f)
                ) {
                    if(loading) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.width(64.dp),
                                color = MaterialTheme.colorScheme.secondary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            )
                        }
                    } else if(character != null) {
                        SamodelkinCharacterDisplay(character = character)
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(id = R.string.error_loading_character_label),
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 32.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Box(
                        modifier = Modifier.weight(0.5f)
                    ) {
                        SamodelkinButton(
                            text = stringResource(R.string.generate_new_random_label),
                            onClick = onGenerateRandomCharacter
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Box(
                        modifier = Modifier.weight(0.5f)
                    ) {
                        SamodelkinButton(
                            text = stringResource(R.string.api_label),
                            enabled = apiButtonIsEnabled,
                            onClick = onRequestApiCharacter
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    SamodelkinButton(
                        text = stringResource(R.string.save_to_codex_label),
                        enabled = (!loading && character != null),                  // disable button if character is null
                        onClick = { onSaveCharacter( character!! ) }    // button is only enabled when not null
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewNewCharacterScreen() {
    val characterState = remember { mutableStateOf(SamodelkinCharacterGenerator.generateRandomCharacter()) }
    NewCharacterScreen(
        character = characterState.value,
        onGenerateRandomCharacter = { characterState.value = SamodelkinCharacterGenerator.generateRandomCharacter() },
        onSaveCharacter = { },
        apiButtonIsEnabled = true,
        onRequestApiCharacter = { }
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewNewCharacterScreenLoading() {
    val characterState = remember { mutableStateOf(SamodelkinCharacterGenerator.generateRandomCharacter()) }
    NewCharacterScreen(
        loading = true,
        character = null,
        onGenerateRandomCharacter = { characterState.value = SamodelkinCharacterGenerator.generateRandomCharacter() },
        onSaveCharacter = { },
        apiButtonIsEnabled = true,
        onRequestApiCharacter = { }
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewNewCharacterScreenError() {
    val characterState = remember { mutableStateOf(SamodelkinCharacterGenerator.generateRandomCharacter()) }
    NewCharacterScreen(
        loading = false,
        character = null,
        onGenerateRandomCharacter = { characterState.value = SamodelkinCharacterGenerator.generateRandomCharacter() },
        onSaveCharacter = { },
        apiButtonIsEnabled = true,
        onRequestApiCharacter = { }
    )
}

@Preview(showBackground = true, device = "spec:parent=pixel_5,orientation=landscape")
@Composable
private fun PreviewNewCharacterScreenLandscape() {
    val characterState = remember { mutableStateOf(SamodelkinCharacterGenerator.generateRandomCharacter()) }
    NewCharacterScreen(
        character = characterState.value,
        onGenerateRandomCharacter = { characterState.value = SamodelkinCharacterGenerator.generateRandomCharacter() },
        onSaveCharacter = { },
        apiButtonIsEnabled = true,
        onRequestApiCharacter = { }
    )
}

@Preview(showBackground = true, device = "spec:parent=pixel_5,orientation=landscape")
@Composable
private fun PreviewNewCharacterScreenLandscapeLoading() {
    val characterState = remember { mutableStateOf(SamodelkinCharacterGenerator.generateRandomCharacter()) }
    NewCharacterScreen(
        loading = true,
        character = null,
        onGenerateRandomCharacter = { characterState.value = SamodelkinCharacterGenerator.generateRandomCharacter() },
        onSaveCharacter = { },
        apiButtonIsEnabled = true,
        onRequestApiCharacter = { }
    )
}
@Preview(showBackground = true, device = "spec:parent=pixel_5,orientation=landscape")
@Composable
private fun PreviewNewCharacterScreenLandscapeError() {
    val characterState = remember { mutableStateOf(SamodelkinCharacterGenerator.generateRandomCharacter()) }
    NewCharacterScreen(
        loading = false,
        character = null,
        onGenerateRandomCharacter = { characterState.value = SamodelkinCharacterGenerator.generateRandomCharacter() },
        onSaveCharacter = { },
        apiButtonIsEnabled = true,
        onRequestApiCharacter = { }
    )
}