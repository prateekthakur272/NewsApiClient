package dev.prateekthakur.newsapiclient.data.remote.api

import dev.prateekthakur.newsapiclient.data.dto.NewsApiResponseDto
import dev.prateekthakur.newsapiclient.data.dto.SourceApiResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET("/everything")
    suspend fun getEverything(@Query("q") query: String? = null): NewsApiResponseDto

    @GET("/top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String? = null,
        @Query("category") category: String? = null,
        @Query("sources") sources: String? = null,
        @Query("q") query: String? = null,
    ): NewsApiResponseDto

    @GET("/top-headlines/sources")
    suspend fun getSources(
        @Query("category") category: String? = null,
        @Query("language") language: String? = null,
        @Query("country") country: String? = null,
    ): SourceApiResponseDto
}