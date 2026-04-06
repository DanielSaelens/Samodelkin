package edu.csci448.examples.samodelkin.ui.viewmodel

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.serialization.saved
import androidx.lifecycle.viewModelScope
import edu.csci448.examples.samodelkin.data.SamodelkinRepo
import edu.csci448.examples.samodelkin.ui.viewmodel.effect.DetailEffect
import edu.csci448.examples.samodelkin.ui.viewmodel.intent.DetailIntent
import edu.csci448.examples.samodelkin.ui.viewmodel.state.DetailState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetailViewModel
internal constructor(
    private val samodelkinRepo: SamodelkinRepo,
    savedStateHandle: SavedStateHandle
) : ViewModel(), IViewModelContract<DetailState, DetailIntent, DetailEffect> {
    companion object {
        private const val LOG_TAG = "448.DetailViewModel"
    }

    private var _savedState: DetailState by savedStateHandle.saved(
        key = "SAVED_DETAIL_STATE",
        init = { DetailState() }
    )
    private val _stateFlow: MutableStateFlow<DetailState> = MutableStateFlow(_savedState)
    override val stateFlow: StateFlow<DetailState> = _stateFlow.asStateFlow()

    private val _effectFlow: MutableStateFlow<DetailEffect?> = MutableStateFlow(null)
    override val effectFlow: SharedFlow<DetailEffect?> = _effectFlow.asSharedFlow()


    override fun handleIntent(intent: DetailIntent) {
        when (intent) {
            is DetailIntent.LoadCharacter -> {
                Log.d(LOG_TAG, "handling load character intent for UUID ${intent.uuid}")
                viewModelScope.launch {
                    _stateFlow.update { state ->
                        _savedState = state.copy(
                            character = samodelkinRepo.getCharacter(intent.uuid)
                        )
                        _savedState
                    }
                }
            }

            is DetailIntent.DeleteCharacterByUUID -> {
                Log.d(LOG_TAG, "handling delete character ${intent.uuid}")
                viewModelScope.launch {
                    val character = _stateFlow.value.character
                    if (character != null) {
                        _effectFlow.update {
                            if (samodelkinRepo.deleteCharacter(character) > 0) {
                                DetailEffect.DeleteSucceeded
                            } else {
                                DetailEffect.DeleteFailed
                            }
                        }
                    }
                }
            }
        }
    }
}
