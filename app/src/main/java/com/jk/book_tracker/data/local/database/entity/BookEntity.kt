package com.jk.book_tracker.data.local.database.entity

import androidx.room3.Entity
import androidx.room3.Ignore
import androidx.room3.PrimaryKey
import com.jk.book_tracker.domain.Book
import com.jk.book_tracker.domain.ReadingStatus
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: String,
    @Ignore val openLibKey: String? = null,
    val cover: String?,
    val title: String,
    val subtitle: String?,
    val description: String?,
    val author: String?,
    val readingStatus: ReadingStatus,
    val rating: Int?,
    val pageCount: Int?,
    val publisher: String?,
    val isbn: String?,
    val notes: String?,
    val addedAt: Long,
)

fun BookEntity.toDomain(): Book = Book(
    id = id,
    openLibKey = openLibKey,
    cover = cover,
    title = title,
    subtitle = subtitle,
    description = description,
    author = author,
    readingStatus = readingStatus,
    rating = rating,
    pageCount = pageCount,
    publisher = publisher,
    isbn = isbn,
    notes = notes,
    addedAt = addedAt,
)

fun Book.toEntity(): BookEntity = BookEntity(
    id = id,
    openLibKey = openLibKey,
    cover = cover,
    title = title,
    subtitle = subtitle,
    description = description,
    author = author,
    readingStatus = readingStatus,
    rating = rating,
    pageCount = pageCount,
    publisher = publisher,
    isbn = isbn,
    notes = notes,
    addedAt = addedAt,
)