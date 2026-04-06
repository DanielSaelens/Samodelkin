package edu.csci448.examples.samodelkin.ui.list.components

import android.icu.text.DecimalFormat
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.csci448.examples.samodelkin.R
import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import edu.csci448.examples.samodelkin.ui.common.LabelText
import edu.csci448.examples.samodelkin.ui.common.ValueText
import edu.csci448.examples.samodelkin.util.SamodelkinCharacterGenerator

@Composable
fun SamodelkinCharacterListItem(
    character: SamodelkinCharacter,
    onSelectCharacter: (SamodelkinCharacter) -> Unit
) {
    val numberFormatter = DecimalFormat("#,###")

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        onClick = { onSelectCharacter(character) }
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(2.dp)
            ) {
                Row(
                    modifier = Modifier.weight(0.5f)
                ) {
                    LabelText(
                        modifier = Modifier.weight(0.15f),
                        text = stringResource(id = R.string.list_label_name)
                    )
                    ValueText(
                        modifier = Modifier.weight(0.35f),
                        text = character.name
                    )
                }
                Row(
                    modifier = Modifier.weight(0.5f)
                ) {
                    LabelText(
                        modifier = Modifier.weight(0.25f),
                        text = stringResource(id = R.string.list_label_profession)
                    )
                    ValueText(
                        modifier = Modifier.weight(0.25f),
                        text = character.profession
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(2.dp)
            ) {
                Row(
                    modifier = Modifier.weight(0.5f)
                ) {
                    LabelText(
                        modifier = Modifier.weight(0.15f),
                        text = stringResource(id = R.string.list_label_race)
                    )
                    ValueText(
                        modifier = Modifier.weight(0.35f),
                        text = character.race
                    )
                }
                Row(
                    modifier = Modifier.weight(0.5f)
                ) {
                    LabelText(
                        modifier = Modifier.weight(0.25f),
                        text = stringResource(id = R.string.list_label_elemental)
                    )
                    ValueText(
                        modifier = Modifier.weight(0.25f),
                        text = character.elemental
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(2.dp)
            ) {
                LabelText(
                    text = stringResource(id = R.string.list_label_level)
                )
                ValueText(
                    modifier = Modifier.weight(0.25f),
                    text = character.level.toString()
                )
                LabelText(
                    text = stringResource(id = R.string.list_label_hp)
                )
                ValueText(
                    modifier = Modifier.weight(0.25f),
                    text = numberFormatter.format(character.hp)
                )
                LabelText(
                    text = stringResource(id = R.string.list_label_mp)
                )
                ValueText(
                    modifier = Modifier.weight(0.25f),
                    text = numberFormatter.format(character.mp)
                )
                LabelText(
                    text = stringResource(id = R.string.list_label_xp)
                )
                ValueText(
                    modifier = Modifier.weight(0.25f),
                    text = numberFormatter.format(character.xp)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(2.dp)
            ) {
                LabelText(
                    text = stringResource(id = R.string.list_label_dex_short)
                )
                ValueText(
                    modifier = Modifier.weight(0.3f),
                    text = character.dexterity.toString()
                )
                LabelText(
                    text = stringResource(id = R.string.list_label_wis_short)
                )
                ValueText(
                    modifier = Modifier.weight(0.3f),
                    text = character.wisdom.toString()
                )
                LabelText(
                    text = stringResource(id = R.string.list_label_str_short)
                )
                ValueText(
                    modifier = Modifier.weight(0.3f),
                    text = character.strength.toString()
                )
                LabelText(
                    text = stringResource(id = R.string.list_label_int_short)
                )
                ValueText(
                    modifier = Modifier.weight(0.3f),
                    text = character.intelligence.toString()
                )
                LabelText(
                    text = stringResource(id = R.string.list_label_cha_short)
                )
                ValueText(
                    modifier = Modifier.weight(0.3f),
                    text = character.charisma.toString()
                )
                LabelText(
                    text = stringResource(id = R.string.list_label_con_short)
                )
                ValueText(
                    modifier = Modifier.weight(0.3f),
                    text = character.constitution.toString()
                )
            }
        }
    }
}

@Preview
@Composable
private fun PreviewSamodelkinCharacterListItem() {
    val character = SamodelkinCharacterGenerator.generateRandomCharacter()
    SamodelkinCharacterListItem(
        character = character,
        onSelectCharacter = {}
    )
}