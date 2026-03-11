package dev.prateekthakur.newsapiclient

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dev.prateekthakur.newsapiclient.base.NewsApiBaseClient
import dev.prateekthakur.newsapiclient.data.remote.api.NewsApi
import dev.prateekthakur.newsapiclient.data.remote.interceptor.AuthInterceptor
import dev.prateekthakur.newsapiclient.exception.NewsApiClientException
import dev.prateekthakur.newsapiclient.mapper.toDomain
import dev.prateekthakur.newsapiclient.model.NewsArticle
import dev.prateekthakur.newsapiclient.model.Source
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import kotlin.coroutines.cancellation.CancellationException


class NewsApiClient(apiKey: String) : NewsApiBaseClient {

    private var api: NewsApi

    init {
        val authInterceptor = AuthInterceptor(apiKey)
        val client = OkHttpClient.Builder().addInterceptor(authInterceptor).build()
        val json = Json
        val contentType = "application/json".toMediaType()
        val retrofit = Retrofit.Builder()
            .client(client)
            .addConverterFactory(json.asConverterFactory(contentType))
            .baseUrl("https://newsapi.org/v2/")
            .build()

        api = retrofit.create(NewsApi::class.java)
    }

    override suspend fun getEverything(query: String?): List<NewsArticle> {
        try {
            return api.getEverything(query).articles.map { it.toDomain() }
        }catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            throw NewsApiClientException(e.message, e)
        }
    }

    override suspend fun getTopHeadlines(
        country: String?,
        category: String?,
        sources: String?,
        query: String?
    ): List<NewsArticle> {
        try {
            return api.getTopHeadlines(country, category, sources, query).articles.map { it.toDomain() }
        }catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            throw NewsApiClientException(e.message, e)
        }
    }

    override suspend fun getSources(
        category: String?,
        language: String?,
        country: String?
    ): List<Source> {
        try {
            return api.getSources(category, language, country).sources.map { it.toDomain() }
        }catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            throw NewsApiClientException(e.message, e)
        }
    }
}