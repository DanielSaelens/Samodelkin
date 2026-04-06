package edu.csci448.examples.samodelkin.data

import android.content.Context
import android.util.Log
import androidx.room.Delete
import androidx.room.Query
import edu.csci448.examples.samodelkin.data.database.SamodelkinDao
import edu.csci448.examples.samodelkin.data.database.SamodelkinDatabase
import edu.csci448.examples.samodelkin.util.SamodelkinCharacterGenerator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class SamodelkinRepo private constructor(private val samodelkinDao: SamodelkinDao) {
    companion object {
        private const val LOG_TAG = "448.SamodelkinRepo"
        @Volatile private var INSTANCE: SamodelkinRepo? = null
        fun getInstance(context: Context): SamodelkinRepo {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {
                    val database = SamodelkinDatabase.getInstance(context)
                    instance = SamodelkinRepo(database.samodelkinDao)
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
    suspend fun addCharacter(character: SamodelkinCharacter) =
        samodelkinDao.addCharacter(character)

    fun getCharacters(): Flow<List<SamodelkinCharacter>> =
        samodelkinDao.getCharacters()

    suspend fun getCharacter(id: UUID): SamodelkinCharacter? =
        samodelkinDao.getCharacter(id)

    suspend fun deleteCharacter(character: SamodelkinCharacter): Int =
        samodelkinDao.deleteCharacter(character)


}








