package edu.csci448.examples.samodelkin.ui.navigation.specs

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import edu.csci448.examples.samodelkin.R
import edu.csci448.examples.samodelkin.ui.details.SamodelkinCharacterDetailScreen
import edu.csci448.examples.samodelkin.ui.viewmodel.DetailViewModel
import edu.csci448.examples.samodelkin.ui.viewmodel.ListViewModel
import edu.csci448.examples.samodelkin.ui.viewmodel.NewCharacterViewModel
import edu.csci448.examples.samodelkin.ui.viewmodel.SamodelkinViewModelFactory
import edu.csci448.examples.samodelkin.ui.viewmodel.collectInLaunchedEffect
import edu.csci448.examples.samodelkin.ui.viewmodel.effect.DetailEffect
import edu.csci448.examples.samodelkin.ui.viewmodel.intent.DetailIntent
import java.util.UUID

data object DetailScreenSpec : IScreenSpec {
    private const val LOG_TAG = "448.DetailScreenSpec"

    private const val ROUTE_BASE = "detail"
    private const val ARG_UUID_NAME = "uuid"

    private fun buildFullRoute(argVal: String): String {
        var fullRoute = ROUTE_BASE
        if(argVal == ARG_UUID_NAME) {
            fullRoute += "/{$argVal}"
            Log.d(LOG_TAG, "Built base route $fullRoute")
        } else {
            fullRoute += "/$argVal"
            Log.d(LOG_TAG, "Built specific route $fullRoute")
        }
        return fullRoute
    }

    override val route = buildFullRoute(ARG_UUID_NAME)

    override val arguments: List<NamedNavArgument> = listOf(
        navArgument(ARG_UUID_NAME) {
            type = NavType.StringType
        }
    )
    override val title = R.string.app_name

    override fun buildRoute(vararg args: String?): String = buildFullRoute(args[0] ?: ARG_UUID_NAME)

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

        )[DetailViewModel::class]
        val (state, dispatcher, effects) = viewModel.use(navBackStackEntry)
        val argUUID = navBackStackEntry.arguments?.getString(ARG_UUID_NAME) ?: ""
        LaunchedEffect(Unit) {
            dispatcher.invoke( DetailIntent.LoadCharacter(UUID.fromString(argUUID)))
        }
        effects.collectInLaunchedEffect {
            when(it) {
                is DetailEffect.DeleteSucceeded -> navController.navigateUp()
                is DetailEffect.DeleteFailed -> {}
                null -> {}
            }
        }

        if( state.character != null) {
            SamodelkinCharacterDetailScreen(
                modifier = modifier,
                character = state.character
            )

        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.width(64.dp),
                    color = MaterialTheme.colorScheme.secondary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                )
            }
        }


    }
    @Composable
    override fun TopAppBarActions(
        navController: NavHostController,
        navBackStackEntry: NavBackStackEntry?)
    {
        val context = LocalContext.current
        val viewModel = ViewModelProvider(
            store = navBackStackEntry!!.viewModelStore,
            factory = SamodelkinViewModelFactory(),
            defaultCreationExtras = SamodelkinViewModelFactory.creationExtras(
                navBackStackEntry.defaultViewModelCreationExtras,
                context
            )
        )[DetailViewModel::class]
        val (state, dispatcher, effects) = viewModel.use(navBackStackEntry!!)
        IconButton(
            onClick = {
               val resources = context.resources
                val sendIntent = android.content.Intent().apply {
                    action = android.content.Intent.ACTION_SEND
                    type = "text/plain"
                    putExtra(
                        android.content.Intent.EXTRA_SUBJECT,
                        "Check out my new SamodelkinCharacter!"
                    )
                    putExtra(
                        android.content.Intent.EXTRA_TEXT,
                        resources.getString(
                            R.string.send_character_msg_formatter,
                            state.character?.name,
                            state.character?.race,
                            state.character?.profession
                        )
                    )


                }
                val chooser = android.content.Intent.createChooser(sendIntent, "Share Samodelkin Character")
                context.startActivity(chooser)
            }
        ) {
            Image(
                painter = painterResource(id = R.drawable.share),
                contentDescription = "Share character",
                colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(
                    androidx.compose.ui.graphics.Color.Black
                )
            )
        }
        IconButton(
            enabled = state.character != null,
            onClick = {
                state.character?.let {
                    dispatcher.invoke(DetailIntent.DeleteCharacterByUUID(it.id))
                }
            }

        ) {
            Image(
                painter = painterResource(id = R.drawable.delete_forever),
                contentDescription = stringResource(id = R.string.menu_delete_character_desc)
            )
        }



    }
}