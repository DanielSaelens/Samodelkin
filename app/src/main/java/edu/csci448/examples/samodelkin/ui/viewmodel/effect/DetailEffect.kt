package edu.csci448.examples.samodelkin.ui.viewmodel.effect

sealed class DetailEffect : SamodelkinEffect() {
    object DeleteSucceeded : DetailEffect()
    object DeleteFailed : DetailEffect()
}