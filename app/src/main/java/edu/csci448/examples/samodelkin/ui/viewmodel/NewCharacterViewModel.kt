package edu.csci448.examples.samodelkin.ui.viewmodel

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.serialization.saved
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.csci448.examples.samodelkin.data.SamodelkinRepo
import edu.csci448.examples.samodelkin.ui.viewmodel.effect.NewCharacterEffect
import edu.csci448.examples.samodelkin.ui.viewmodel.intent.NewCharacterIntent
import edu.csci448.examples.samodelkin.ui.viewmodel.state.NewCharacterState
import edu.csci448.examples.samodelkin.util.SamodelkinCharacterGenerator
import edu.csci448.examples.samodelkin.util.api.SamodelkinFetchr
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.collectLatest

class NewCharacterViewModel
internal constructor(
    private val samodelkinRepo: SamodelkinRepo,
    savedStateHandle: SavedStateHandle,
): ViewModel(), IViewModelContract<NewCharacterState, NewCharacterIntent, NewCharacterEffect> {
    private val _samodelkinFetchr = SamodelkinFetchr()
    companion object {
        private const val LOG_TAG = "448.NewCharacterViewModel"
    }

    private var _savedState: NewCharacterState by savedStateHandle.saved(
        key = "SAVED_NEW_CHARACTER_STATE",
        init = { NewCharacterState() }
    )

    private val _stateFlow: MutableStateFlow<NewCharacterState> = MutableStateFlow(_savedState)
    override val stateFlow: StateFlow<NewCharacterState> = _stateFlow.asStateFlow()
    private val _effectFlow: MutableStateFlow<NewCharacterEffect?> = MutableStateFlow(NewCharacterEffect.Initialized)
    override val effectFlow: SharedFlow<NewCharacterEffect?> = _effectFlow.asSharedFlow()

    override fun handleIntent(intent: NewCharacterIntent) = when(intent) {
        is NewCharacterIntent.AddCharacter -> {
            Log.d(LOG_TAG, "handling add character ${intent.character}")
            viewModelScope.launch {
                samodelkinRepo.addCharacter(intent.character)
            }
            _effectFlow.update { NewCharacterEffect.SaveSucceeded(intent.character.name) }
        }
        is NewCharacterIntent.GenerateRandomCharacter -> {
            Log.d(LOG_TAG, "generating new random character")
            _stateFlow.update { state ->
                _savedState = state.copy(
                    loading = false,
                    character = SamodelkinCharacterGenerator.generateRandomCharacter(intent.context)
                )
                _savedState
            }
            _effectFlow.update { null }
        }
        is NewCharacterIntent.RequestApiCharacter -> {  // ADD this new case
            _stateFlow.update { state ->
                _savedState = state.copy(loading = true)
                _savedState
            }
            _effectFlow.update { null }
            _samodelkinFetchr.getCharacter()
        }

    }
    init {
        viewModelScope.launch {
            _samodelkinFetchr.characterFlow.collectLatest { character ->
                Log.d(LOG_TAG, "character collected: $character")
                if(character != null){
                    Log.d(LOG_TAG, "valid character received")
                    _stateFlow.update { state ->
                        _savedState = state.copy(
                            loading = false,
                            character = character
                        )
                        _savedState
                    }
                } else {
                    Log.d(LOG_TAG, "null character received")
                    _stateFlow.update { state ->
                        _savedState = state.copy(loading = false)
                        _savedState

                    }
                    _effectFlow.update { NewCharacterEffect.ApiRequestFailed }

                }

            }
        }
    }
}


