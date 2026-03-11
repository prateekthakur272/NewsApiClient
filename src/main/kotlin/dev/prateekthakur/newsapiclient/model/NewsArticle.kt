package dev.prateekthakur.newsapiclient.model

import java.time.Instant

data class NewsArticle(
    val source: ArticleSource? = null,
    val author: String? = null,
    val title: String? = null,
    val description: String? = null,
    val url: String? = null,
    val urlToImage: String? = null,
    val publishedAt: Instant? = null,
    val content: String? = null,
)
