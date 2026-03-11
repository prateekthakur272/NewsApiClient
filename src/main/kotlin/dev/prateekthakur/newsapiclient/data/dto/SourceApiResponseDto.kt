package dev.prateekthakur.newsapiclient.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class SourceApiResponseDto(
    val status: String,
    val sources: List<SourceDto>
)
