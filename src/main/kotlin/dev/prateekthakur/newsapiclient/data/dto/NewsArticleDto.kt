package dev.prateekthakur.newsapiclient.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class NewsArticleDto(
    val source: ArticleSourceDto?,
    val author: String?,
    val title: String?,
    val description: String?,
    val url: String?,
    val publishedAt: String?,
    val content: String?,
    val urlToImage: String?
)
