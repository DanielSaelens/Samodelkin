package edu.csci448.examples.samodelkin.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.serialization.saved
import androidx.lifecycle.viewModelScope
import edu.csci448.examples.samodelkin.data.SamodelkinRepo
import edu.csci448.examples.samodelkin.ui.viewmodel.effect.ListEffect
import edu.csci448.examples.samodelkin.ui.viewmodel.intent.ListIntent
import edu.csci448.examples.samodelkin.ui.viewmodel.state.ListState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ListViewModel
internal constructor(
    private val samodelkinRepo: SamodelkinRepo,
    savedStateHandle: SavedStateHandle
) : ViewModel(), IViewModelContract<ListState, ListIntent, ListEffect> {
    companion object {
        private const val LOG_TAG = "448.ListViewModel"
    }

    private var _savedState: ListState by savedStateHandle.saved(
        key = "SAVED_LIST_STATE",
        init = { ListState() }
    )
    private val _stateFlow: MutableStateFlow<ListState> = MutableStateFlow(_savedState)
    override val stateFlow: StateFlow<ListState> = _stateFlow.asStateFlow()

    private val _effectFlow: MutableStateFlow<ListEffect?> = MutableStateFlow(null)
    override val effectFlow: SharedFlow<ListEffect?> = _effectFlow.asSharedFlow()

    init {
        viewModelScope.launch {
            samodelkinRepo.getCharacters().collectLatest { characterList ->
                _stateFlow.update { state ->
                    _savedState = state.copy(
                        loading = false,
                        characters = characterList
                    )
                    _savedState
                }
            }
        }
    }

    override fun handleIntent(intent: ListIntent) {

    }
}