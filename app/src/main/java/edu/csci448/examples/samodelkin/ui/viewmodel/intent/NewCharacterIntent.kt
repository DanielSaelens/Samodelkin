package edu.csci448.examples.samodelkin.ui.viewmodel.intent

import android.content.Context
import edu.csci448.examples.samodelkin.data.SamodelkinCharacter

sealed class NewCharacterIntent : SamodelkinIntent() {
    class GenerateRandomCharacter(val context: Context) : NewCharacterIntent()
    class AddCharacter(val character: SamodelkinCharacter) : NewCharacterIntent()
    object RequestApiCharacter : NewCharacterIntent()
}