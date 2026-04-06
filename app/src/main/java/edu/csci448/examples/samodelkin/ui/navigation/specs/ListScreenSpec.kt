package edu.csci448.examples.samodelkin.ui.navigation.specs

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import edu.csci448.examples.samodelkin.R
import edu.csci448.examples.samodelkin.ui.list.SamodelkinListScreen
import edu.csci448.examples.samodelkin.ui.viewmodel.ListViewModel
import edu.csci448.examples.samodelkin.ui.viewmodel.SamodelkinViewModelFactory
import androidx.compose.foundation.Image

data object ListScreenSpec : IScreenSpec {
    private const val LOG_TAG = "448.ListScreenSpec"

    override val route = "list"
    override val arguments: List<NamedNavArgument> = emptyList()
    override fun buildRoute(vararg args: String?) = route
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

        )[ListViewModel::class]
        val (state, dispatcher, effects) = viewModel.use(navBackStackEntry)
        SamodelkinListScreen(
            modifier = modifier,
            characterList = state.characters,
            onSelectCharacter = { character ->
                navController.navigate(DetailScreenSpec.buildRoute(character.id.toString()))

            }

        )

    }

    @Composable
    override fun TopAppBarActions(
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry?
    ) {
        IconButton(
            onClick = { navController.navigate(NewCharacterScreenSpec.route) }
        ) {
            Image(
                painter = painterResource(id = R.drawable.add_circle),
                contentDescription = stringResource(id = R.string.menu_add_character_desc)
            )
        }

    }
}