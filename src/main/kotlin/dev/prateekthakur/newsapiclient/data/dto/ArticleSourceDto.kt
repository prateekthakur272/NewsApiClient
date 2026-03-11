package dev.prateekthakur.newsapiclient.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class ArticleSourceDto(
    val id: String?,
    val name: String?
)
