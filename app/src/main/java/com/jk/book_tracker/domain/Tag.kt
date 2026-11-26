package com.jk.book_tracker.domain

import java.util.UUID

data class Tag(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
)
