package com.jk.book_tracker.domain

data class BookWithTags(
    val book: Book,
    val tags: List<Tag> = emptyList(),
)
