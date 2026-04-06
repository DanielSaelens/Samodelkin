package edu.csci448.examples.samodelkin.ui.viewmodel.intent

import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import java.util.UUID

sealed class DetailIntent : SamodelkinIntent() {
    class LoadCharacter(val uuid: UUID) : DetailIntent()
    class DeleteCharacterByUUID(val uuid: UUID) : DetailIntent()
}