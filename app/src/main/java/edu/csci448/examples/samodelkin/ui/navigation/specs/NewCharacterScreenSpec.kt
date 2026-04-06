package edu.csci448.examples.samodelkin.ui.navigation.specs

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import edu.csci448.examples.samodelkin.R
import edu.csci448.examples.samodelkin.ui.newcharacter.NewCharacterScreen
import edu.csci448.examples.samodelkin.ui.viewmodel.NewCharacterViewModel
import edu.csci448.examples.samodelkin.ui.viewmodel.SamodelkinViewModelFactory
import edu.csci448.examples.samodelkin.ui.viewmodel.collectInLaunchedEffect
import edu.csci448.examples.samodelkin.ui.viewmodel.effect.NewCharacterEffect
import edu.csci448.examples.samodelkin.ui.viewmodel.intent.NewCharacterIntent
import edu.csci448.examples.samodelkin.util.NetworkConnectionUtil

data object NewCharacterScreenSpec : IScreenSpec {
    private const val LOG_TAG = "448.NewCharacterScreenSpec"

    override val route = "newCharacter"
    override val arguments: List<NamedNavArgument> = emptyList()
    override fun buildRoute(vararg args: String?): String = route
    override val title = R.string.app_name

    @Composable
    override fun Content(
        modifier: Modifier,
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry
    ) {
        val context = LocalContext.current
        val viewModel = ViewModelProvider(
            store = navBackStackEntry.viewModelStore,
            factory = SamodelkinViewModelFactory(),
            defaultCreationExtras = SamodelkinViewModelFactory.creationExtras(
                navBackStackEntry.defaultViewModelCreationExtras,
                context
            )
        )[NewCharacterViewModel::class]
        val (state, dispatcher, effects) = viewModel.use(navBackStackEntry)

        effects.collectInLaunchedEffect {
            when(it) {
                is NewCharacterEffect.Initialized -> {
                    dispatcher.invoke(NewCharacterIntent.GenerateRandomCharacter(context))
                }
                is NewCharacterEffect.SaveSucceeded -> {
                    navController.navigateUp()
                }
                is NewCharacterEffect.ApiRequestFailed -> {
                    Toast.makeText(context, "API request failed", Toast.LENGTH_SHORT).show()
                }
                null -> {}
            }
        }
            NewCharacterScreen(
                modifier = modifier,
                loading = state.loading,
                character = state.character,
                onGenerateRandomCharacter = {
                    dispatcher.invoke(NewCharacterIntent.GenerateRandomCharacter(context))
                },
                onSaveCharacter = { character ->
                    dispatcher.invoke(NewCharacterIntent.AddCharacter(character))
                },
                apiButtonIsEnabled = NetworkConnectionUtil.isNetworkAvailableAndConnected(context),
                onRequestApiCharacter = {
                    dispatcher.invoke(NewCharacterIntent.RequestApiCharacter)
                }
            )
    }
    @Composable
    override fun TopAppBarActions(
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry?)
    { }
}
