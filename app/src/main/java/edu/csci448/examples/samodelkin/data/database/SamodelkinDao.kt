package edu.csci448.examples.samodelkin.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import edu.csci448.examples.samodelkin.data.SamodelkinCharacter
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface SamodelkinDao {
    @Insert
    suspend fun addCharacter(character: SamodelkinCharacter)

    @Query("SELECT * FROM character")
     fun getCharacters(): Flow<List<SamodelkinCharacter>>

    @Query("SELECT * FROM character WHERE id=(:id)")
    suspend fun getCharacter(id: UUID): SamodelkinCharacter?

    @Delete
   suspend fun deleteCharacter(character: SamodelkinCharacter): Int


}



