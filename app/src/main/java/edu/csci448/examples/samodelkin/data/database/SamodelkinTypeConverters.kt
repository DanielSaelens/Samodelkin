package edu.csci448.examples.samodelkin.data.database

import androidx.room.TypeConverter
import java.util.UUID

class SamodelkinTypeConverters {

    @TypeConverter
    fun fromUUID(uuid: UUID?) = uuid?.toString()

    @TypeConverter
    fun toUUID(uuid: String?) = UUID.fromString(uuid)

    @TypeConverter
    fun fromListStringToString(list: List<String>): String =
            list.foldIndexed("") { index, prior, item ->
                if (index > 0) {
                    "$prior,$item"
                } else {
                    item
                }
            }


    @TypeConverter
    fun toListStringFromString(listString: String?) =
        listString?.split(",") ?: emptyList()
}