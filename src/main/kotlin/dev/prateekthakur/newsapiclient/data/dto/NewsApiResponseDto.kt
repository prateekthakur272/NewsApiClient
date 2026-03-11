package dev.prateekthakur.newsapiclient.data.dto

data class NewsApiResponseDto(
    val status: String,
    val totalResults: Int,
    val articles: List<NewsArticleDto>
)
