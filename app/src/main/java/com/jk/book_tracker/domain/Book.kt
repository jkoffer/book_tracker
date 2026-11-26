package com.jk.book_tracker.domain

import kotlin.uuid.Uuid

data class Book(
    val id: String = Uuid.random().toString(),
    val openLibKey: String? = null,
    val cover: String? = null,
    val title: String,
    val subtitle: String? = null,
    val description: String? = null,
    val author: String? = null,
    val readingStatus: ReadingStatus = ReadingStatus.FINISHED,
    val rating: Int? = null,
    val pageCount: Int? = null,
    val publisher: String? = null,
    val isbn: String? = null,
    val notes: String? = null,
    val addedAt: Long = System.currentTimeMillis(),
)
