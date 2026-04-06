package edu.csci448.examples.samodelkin.ui.viewmodel.state

import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import kotlinx.serialization.Serializable

@Serializable
data class DetailState(
    val character: SamodelkinCharacter? = null
) : SamodelkinState