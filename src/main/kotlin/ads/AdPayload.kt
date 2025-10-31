package com.corexero.ads

import kotlinx.serialization.Serializable

@Serializable
data class AdPayload(
    val title: String? = null,
    val subtitle: String? = null
)
