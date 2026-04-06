package edu.csci448.examples.samodelkin.ui.details.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import edu.csci448.examples.samodelkin.R
import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import edu.csci448.examples.samodelkin.ui.common.LabelText
import edu.csci448.examples.samodelkin.ui.common.ValueText
import edu.csci448.examples.samodelkin.util.SamodelkinCharacterGenerator

@Composable
fun DeleteCharacterConfirmationDialog(
    character: SamodelkinCharacter,
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = true
        )
    ) {
        Card {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LabelText(
                    text = stringResource(id = R.string.dialog_title),
                    fontSize = 20.sp,
                )
                ValueText(
                    modifier = Modifier.padding(top = 8.dp),
                    text = stringResource(id = R.string.dialog_message, "\n\n" + character.name)
                )
                Row {
                    TextButton(
                        onClick = onDismissRequest
                    ) {
                        LabelText(
                            text = stringResource(id = R.string.dialog_negative_label)
                        )
                    }
                    TextButton(
                        onClick = onConfirmation
                    ) {
                        LabelText(
                            text = stringResource(id = R.string.dialog_positive_label)
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewDeleteCharacterConfirmationDialog() {
    DeleteCharacterConfirmationDialog(
        character = SamodelkinCharacterGenerator.generateRandomCharacter(),
        onDismissRequest = {},
        onConfirmation = {}
    )
}