package com.jk.book_tracker.data.local.database.relation

import androidx.room3.Embedded
import androidx.room3.Junction
import androidx.room3.Relation
import com.jk.book_tracker.data.local.database.entity.BookEntity
import com.jk.book_tracker.data.local.database.entity.BookTagCrossRefEntity
import com.jk.book_tracker.data.local.database.entity.TagEntity
import com.jk.book_tracker.data.local.database.entity.toDomain
import com.jk.book_tracker.data.local.database.entity.toEntity
import kotlinx.serialization.Serializable

@Serializable
data class BookWithTags(
    @Embedded val book: BookEntity,

    @Relation(
        parentColumns = ["id"],
        entityColumns = ["id"],
        associateBy = Junction(
            value = BookTagCrossRefEntity::class,
            parentColumns = ["bookId"],
            entityColumns = ["tagId"]
        )
    )

    val tags: List<TagEntity>
)

fun BookWithTags.toDomain(): com.jk.book_tracker.domain.BookWithTags =
    com.jk.book_tracker.domain.BookWithTags(
        book = book.toDomain(),
        tags = tags.map { it.toDomain() },
    )

fun com.jk.book_tracker.domain.BookWithTags.toEntity(): BookWithTags =
    BookWithTags(
        book = book.toEntity(),
        tags = tags.map { it.toEntity() },
    )