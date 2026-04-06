package edu.csci448.examples.samodelkin.ui.viewmodel.state

import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import kotlinx.serialization.Serializable

@Serializable
data class NewCharacterState(
    val loading: Boolean = true,
    val character: SamodelkinCharacter? = null
) : SamodelkinState