package com.corexero.ads

import kotlinx.serialization.Serializable

@Serializable
data class AdDto(
    val page: String,
    val type: AdType,
    val position: Int,
    val adId: String,
    val active: Boolean,
    val payload: AdPayload
)
