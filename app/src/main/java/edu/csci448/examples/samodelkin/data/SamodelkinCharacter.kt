package edu.csci448.examples.samodelkin.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import java.util.UUID
import kotlinx.serialization.SerialName

@Serializable
@Entity(tableName = "character")
data class SamodelkinCharacter(
    val name: String,
    val race: String,
    val profession: String,
    val hometown: String,
    val inventory: List<String>,
    val elemental: String,
    val level: Int,
    val hp: Int,
    val mp: Int,
    val xp: Int,
    val dexterity: Int,
    val wisdom: Int,
    val strength: Int,
    val intelligence: Int,
    val constitution: Int,
    val charisma: Int,

    @ColumnInfo(name = "avatar")
    @SerialName("avatar")
    val avatarAssetPath: String? = null,
    @Serializable(with = UUIDSerializer::class)
    @PrimaryKey val id: UUID = UUID.randomUUID()
)

object UUIDSerializer : KSerializer<UUID> {
    override val descriptor = PrimitiveSerialDescriptor("UUID", PrimitiveKind.STRING)
    override fun deserialize(decoder: Decoder): UUID {
        return UUID.fromString(decoder.decodeString())
    }
    override fun serialize(encoder: Encoder, value: UUID) {
        encoder.encodeString(value.toString())
    }
}