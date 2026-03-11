package dev.prateekthakur.newsapiclient.exception

class NewsApiClientException(
    message: String? = null,
    cause: Throwable? = null,
) : RuntimeException(message, cause)