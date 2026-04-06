package edu.csci448.examples.samodelkin.ui.common

import android.content.res.Configuration
import android.icu.text.DecimalFormat
import android.util.Log
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.csci448.examples.samodelkin.R
import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import edu.csci448.examples.samodelkin.util.SamodelkinCharacterGenerator

private const val LOG_TAG = "448.SamodelkinCharacterDisplay"

@Composable
fun SamodelkinCharacterDisplay(character: SamodelkinCharacter) {
    val imageSize = with(LocalDensity.current) { 300.toDp() }
    val numberFormatter = DecimalFormat("#,###")

    when (LocalConfiguration.current.orientation) {
        Configuration.ORIENTATION_LANDSCAPE -> {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier.fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(imageSize)
                            .height(imageSize)
                            .border(width = 2.dp, color = MaterialTheme.colorScheme.primary)
                    ) {
                        Log.d(LOG_TAG, "Displaying avatar \"${character.avatarAssetPath}\"")
                        AvatarImage(
                            imageSize = imageSize,
                            assetPath = character.avatarAssetPath
                        )
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(
                    modifier = Modifier.weight(0.5f)
                ) {
                    SamodelkinCharacterAttributeDisplay(
                        attributeName = stringResource(id = R.string.name_label),
                        attributeValue = character.name
                    )
                    Spacer(modifier = Modifier.weight(0.1f))
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        SamodelkinCharacterAttributeDisplay(
                            modifier = Modifier.weight(0.5f),
                            attributeName = stringResource(id = R.string.race_label),
                            attributeValue = character.race
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        SamodelkinCharacterAttributeDisplay(
                            modifier = Modifier.weight(0.5f),
                            attributeName = stringResource(id = R.string.elemental_label),
                            attributeValue = character.elemental
                        )
                    }
                    Spacer(modifier = Modifier.weight(0.1f))
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        SamodelkinCharacterAttributeDisplay(
                            modifier = Modifier.weight(0.5f),
                            attributeName = stringResource(id = R.string.profession_label),
                            attributeValue = character.profession
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        SamodelkinCharacterAttributeDisplay(
                            modifier = Modifier.weight(0.5f),
                            attributeName = stringResource(id = R.string.hometown_label),
                            attributeValue = character.hometown
                        )
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(
                    modifier = Modifier.weight(0.15f)
                ) {
                    SamodelkinCharacterAttributeDisplay(
                        attributeName = stringResource(id = R.string.level_label),
                        attributeValue = character.level.toString()
                    )
                    Spacer(modifier = Modifier.weight(0.1f))
                    SamodelkinCharacterAttributeDisplay(
                        attributeName = stringResource(id = R.string.hp_label),
                        attributeValue = numberFormatter.format(character.hp)
                    )
                    Spacer(modifier = Modifier.weight(0.1f))
                    SamodelkinCharacterAttributeDisplay(
                        attributeName = stringResource(id = R.string.mp_label),
                        attributeValue = numberFormatter.format(character.mp)
                    )
                    Spacer(modifier = Modifier.weight(0.1f))
                    SamodelkinCharacterAttributeDisplay(
                        attributeName = stringResource(id = R.string.xp_label),
                        attributeValue = numberFormatter.format(character.xp)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(
                    modifier = Modifier.weight(0.5f)
                ) {
                    StatsSection(
                        dexterity = character.dexterity,
                        strength = character.strength,
                        wisdom = character.wisdom,
                        intelligence = character.intelligence,
                        charisma = character.charisma,
                        constitution = character.constitution
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    InventorySection(
                        inventory = character.inventory,
                        numColumns = 2
                    )
                }
            }
        }
        else -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(imageSize)
                            .height(imageSize)
                            .border(width = 2.dp, color = MaterialTheme.colorScheme.primary)
                    ) {
                        Log.d(LOG_TAG, "Displaying avatar \"${character.avatarAssetPath}\"")
                        AvatarImage(
                            imageSize = imageSize,
                            assetPath = character.avatarAssetPath
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SamodelkinCharacterAttributeDisplay(
                        modifier = Modifier.weight(0.5f),
                        attributeName = stringResource(id = R.string.name_label),
                        attributeValue = character.name
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SamodelkinCharacterAttributeDisplay(
                        modifier = Modifier.weight(0.5f),
                        attributeName = stringResource(id = R.string.race_label),
                        attributeValue = character.race
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    SamodelkinCharacterAttributeDisplay(
                        modifier = Modifier.weight(0.5f),
                        attributeName = stringResource(id = R.string.elemental_label),
                        attributeValue = character.elemental
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SamodelkinCharacterAttributeDisplay(
                        modifier = Modifier.weight(0.5f),
                        attributeName = stringResource(id = R.string.profession_label),
                        attributeValue = character.profession
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    SamodelkinCharacterAttributeDisplay(
                        modifier = Modifier.weight(0.5f),
                        attributeName = stringResource(id = R.string.hometown_label),
                        attributeValue = character.hometown
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SamodelkinCharacterAttributeDisplay(
                        modifier = Modifier.weight(0.5f),
                        attributeName = stringResource(id = R.string.level_label),
                        attributeValue = character.level.toString()
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    SamodelkinCharacterAttributeDisplay(
                        modifier = Modifier.weight(0.5f),
                        attributeName = stringResource(id = R.string.hp_label),
                        attributeValue = numberFormatter.format(character.hp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    SamodelkinCharacterAttributeDisplay(
                        modifier = Modifier.weight(0.5f),
                        attributeName = stringResource(id = R.string.mp_label),
                        attributeValue = numberFormatter.format(character.mp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    SamodelkinCharacterAttributeDisplay(
                        modifier = Modifier.weight(0.5f),
                        attributeName = stringResource(id = R.string.xp_label),
                        attributeValue = numberFormatter.format(character.xp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                StatsSection(
                    dexterity = character.dexterity,
                    strength = character.strength,
                    wisdom = character.wisdom,
                    intelligence = character.intelligence,
                    charisma = character.charisma,
                    constitution = character.constitution
                )
                Spacer(modifier = Modifier.height(16.dp))
                InventorySection(
                    inventory = character.inventory,
                    numColumns = 3
                )
            }
        }
    }
}

@Composable
private fun StatsSection(dexterity: Int, strength: Int, wisdom: Int, intelligence: Int, charisma: Int, constitution: Int) {
    Column {
        SectionHeader(headerText = stringResource(R.string.stats_label))
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.weight(0.5f)
            ) {
                StatsDisplay(statName = stringResource(id = R.string.dexterity_label), statValue = dexterity)
                StatsDisplay(statName = stringResource(id = R.string.strength_label), statValue = strength)
                StatsDisplay(statName = stringResource(id = R.string.wisdom_label), statValue = wisdom)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier.weight(0.5f)
            ) {
                StatsDisplay(statName = stringResource(id = R.string.intelligence_label), statValue = intelligence)
                StatsDisplay(statName = stringResource(id = R.string.charisma_label), statValue = charisma)
                StatsDisplay(statName = stringResource(id = R.string.constitution_label), statValue = constitution)
            }
        }
    }
}

@Composable
private fun StatsDisplay(statName: String, statValue: Int) {
    Row{
        ValueText(
            text = statName,
            modifier = Modifier.weight(0.7f)
        )
        ValueText(
            text = statValue.toString(),
            modifier = Modifier.weight(0.3f),
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun InventorySection(inventory: List<String>, numColumns: Int) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        SectionHeader(headerText = stringResource(id = R.string.inventory_label_with_num_items, inventory.size))
        Box(
            modifier = Modifier
                .padding(top = 8.dp)
                .border(width = 2.dp, color = MaterialTheme.colorScheme.primary)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                for( i in inventory.indices step numColumns) {
                    item {
                        Row(
                            modifier = Modifier.padding(4.dp)
                        ) {
                            for( j in 0 until numColumns ) {
                                ValueText(
                                    modifier = Modifier.weight( 1.0f / numColumns ),
                                    text = if( i + j < inventory.size ) {
                                        "(${i+j+1}) ${inventory[i + j]}"
                                    } else {
                                        ""
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSamodelkinCharacterDetails() {
    val character = SamodelkinCharacterGenerator.generateRandomCharacter()
    SamodelkinCharacterDisplay(character = character)
}

@Preview(showBackground = true, device = "spec:parent=pixel_5,orientation=landscape")
@Composable
private fun PreviewSamodelkinCharacterDetailsLandscape() {
    val character = SamodelkinCharacterGenerator.generateRandomCharacter()
    SamodelkinCharacterDisplay(character = character)
}