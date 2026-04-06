package edu.csci448.examples.samodelkin.ui.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.MutableCreationExtras
import edu.csci448.examples.samodelkin.data.SamodelkinRepo

class SamodelkinViewModelFactory : ViewModelProvider.Factory {
    companion object {
        private const val LOG_TAG = "448.SamodelkinViewModelFactory"
        private val CONTEXT_KEY = object : CreationExtras.Key<Context> {}
        fun creationExtras(defaultCreationExtras: CreationExtras, context: Context) = MutableCreationExtras(defaultCreationExtras).apply {
            set(CONTEXT_KEY, context)
        }
    }

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>,
        extras: CreationExtras
    ): T =
        with(modelClass) {
            when {
                isAssignableFrom(ListViewModel::class.java) -> {
                    Log.d(LOG_TAG, "creating ListViewModel")
                    val context = checkNotNull(extras[CONTEXT_KEY])
                    val savedStateHandle = extras.createSavedStateHandle()
                    ListViewModel(
                        SamodelkinRepo.getInstance(context),
                        savedStateHandle
                    )
                }
                isAssignableFrom(DetailViewModel::class.java) -> {
                    Log.d(LOG_TAG, "creating DetailViewModel")
                    val context = checkNotNull(extras[CONTEXT_KEY])
                    val savedStateHandle = extras.createSavedStateHandle()
                    DetailViewModel(
                        SamodelkinRepo.getInstance(context),
                        savedStateHandle
                    )
                }
                isAssignableFrom(NewCharacterViewModel::class.java) -> {
                    Log.d(LOG_TAG, "creating NewCharacterViewModel")
                    val context = checkNotNull(extras[CONTEXT_KEY])
                    val savedStateHandle = extras.createSavedStateHandle()
                    NewCharacterViewModel(
                        SamodelkinRepo.getInstance(context),
                        savedStateHandle
                    )
                }
                else -> {
                    Log.e(LOG_TAG, "Unknown ViewModel: $modelClass")
                    throw IllegalArgumentException("Unknown ViewModel")
                }
            }
        } as T
    }