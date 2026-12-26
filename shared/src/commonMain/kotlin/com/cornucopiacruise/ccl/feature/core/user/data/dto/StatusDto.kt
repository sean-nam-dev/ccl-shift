package com.cornucopiacruise.ccl.feature.core.user.data.dto

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

@Serializable(with = UserStatusDTOSerializer::class)
enum class UserStatusDto {
    PENDING,
    ACTIVE,
    DISABLED
}

object UserStatusDTOSerializer : KSerializer<UserStatusDto> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("UserStatusDto", PrimitiveKind.STRING)

    override fun serialize(
        encoder: Encoder,
        value: UserStatusDto
    ) = encoder.encodeString(value.name)

    override fun deserialize(decoder: Decoder): UserStatusDto {
        val raw = decoder.decodeString()
        return UserStatusDto.entries.firstOrNull { it.name == raw }
            ?: UserStatusDto.PENDING
    }
}