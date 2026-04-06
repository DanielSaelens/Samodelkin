package edu.csci448.examples.samodelkin.ui.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import edu.csci448.examples.samodelkin.ui.navigation.specs.IScreenSpec


@Composable
fun SamodelkinTopBar(
    navController: NavHostController
){
    val navBackStackEntryState = navController.currentBackStackEntryAsState()
    IScreenSpec.TopBar(
        navController = navController,
        navBackStackEntry = navBackStackEntryState.value
    )

}



