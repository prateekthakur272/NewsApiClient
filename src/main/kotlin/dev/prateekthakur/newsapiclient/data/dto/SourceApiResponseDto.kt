package dev.prateekthakur.newsapiclient.data.dto

data class SourceApiResponseDto(
    val status: String,
    val sources: List<SourceDto>
)
