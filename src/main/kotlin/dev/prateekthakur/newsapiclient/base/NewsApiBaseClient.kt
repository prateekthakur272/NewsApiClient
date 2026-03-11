package dev.prateekthakur.newsapiclient.base

import dev.prateekthakur.newsapiclient.model.NewsArticle
import dev.prateekthakur.newsapiclient.model.Source

interface NewsApiBaseClient {

    suspend fun getEverything(
        query: String? = null
    ): List<NewsArticle>

    suspend fun getTopHeadlines(
        country: String? = null,
        category: String? = null,
        sources: String? = null,
        query: String? = null,
    ): List<NewsArticle>

    suspend fun getSources(
        category: String? = null,
        language: String? = null,
        country: String? = null,
    ): List<Source>
}