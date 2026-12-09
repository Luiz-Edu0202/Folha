package com.folha.app.model

data class GoogleBooksResponse(
    val items: List<BookItem>? = null
)

data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo
)

data class VolumeInfo(
    val title: String? = null,
    val authors: List<String>? = null,
    val imageLinks: ImageLinks? = null,
    val description: String? = null
)

data class ImageLinks(
    val thumbnail: String? = null
)