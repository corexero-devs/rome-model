package com.corexero.ads

import kotlinx.serialization.Serializable

@Serializable
data class AdsConfig(
    val version: Int,
    val ads: List<AdDto>
)
