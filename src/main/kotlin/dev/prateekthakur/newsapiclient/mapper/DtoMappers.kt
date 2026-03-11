package dev.prateekthakur.newsapiclient.mapper

import dev.prateekthakur.newsapiclient.data.dto.ArticleSourceDto
import dev.prateekthakur.newsapiclient.data.dto.NewsArticleDto
import dev.prateekthakur.newsapiclient.data.dto.SourceDto
import dev.prateekthakur.newsapiclient.model.ArticleSource
import dev.prateekthakur.newsapiclient.model.NewsArticle
import dev.prateekthakur.newsapiclient.model.Source
import java.time.Instant


fun ArticleSourceDto.toDomain(): ArticleSource {
    return ArticleSource(
        id = this.id,
        name = this.name
    )
}


fun NewsArticleDto.toDomain(): NewsArticle {
    return NewsArticle(
        source = source?.toDomain() ?: ArticleSource(null, ""),
        author = author ?: "",
        title = title ?: "",
        description = description ?: "",
        url = url ?: "",
        publishedAt = publishedAt?.let { Instant.parse(it) } ?: Instant.EPOCH,
        content = content ?: "",
        urlToImage = urlToImage ?: ""
    )
}


fun SourceDto.toDomain(): Source {
    return Source(
        id = id,
        name = name,
        description = description,
        url = url,
        category = category,
        language = language,
        country = country,
    )
}