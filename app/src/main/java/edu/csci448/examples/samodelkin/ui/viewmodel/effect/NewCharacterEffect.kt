package edu.csci448.examples.samodelkin.ui.viewmodel.effect

sealed class NewCharacterEffect : SamodelkinEffect() {
    object Initialized : NewCharacterEffect()
    object ApiRequestFailed: NewCharacterEffect()
    class SaveSucceeded(val characterName: String) : NewCharacterEffect()
}