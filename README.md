# NewsApiClient 🗞️


---

NewsApiClient is a lightweight Kotlin library that provides a simple and idiomatic way to interact with the News API. It wraps the HTTP API with a clean Kotlin interface and handles networking, serialization, and error handling internally.

The client is built using modern Kotlin tools including Retrofit for HTTP communication, OkHttp as the underlying HTTP client, and Kotlinx Serialization for JSON parsing.

---

## Features

- Simple Kotlin API for accessing News API endpoints
- Coroutine-based asynchronous networking
- Built-in JSON serialization
- Clean DTO models for API responses
- Custom exception handling
- Easy Gradle/JitPack integration
- Works on any Kotlin/JVM project


## Installation

### Step 1: Add JitPack repository

```kotlin
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
```
> Add it in your settings.gradle.kts at the end of repositories:

### Step 2: Add dependency

```kotlin
dependencies {
    implementation("com.github.prateekthakur:news-api-client:1.0.0")
}
```


### Usage Example
```kotlin

import dev.prateekthakur.newsapiclient.NewsApiClient

suspend fun example() {

    val client = NewsApiClient("YOUR_API_KEY")

    val response = client.getTopHeadlines("technology")

    response.articles.forEach {
        println(it.title)
    }
}
```

---

## Example Response

```kotlin
ArticlesResponseDto(
    status = "ok",
    totalResults = 100,
    articles = [...]
)
```

## Requirements

- Kotlin JVM
- Java 11 or higher


## Dependencies

This library internally uses:

- Retrofit
- OkHttp
- Kotlinx Serialization
- Kotlin Coroutines

`These dependencies are automatically resolved by Gradle.`

## Contributing
> Contributions are welcome. Feel free to open issues or submit pull requests.