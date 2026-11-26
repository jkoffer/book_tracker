package com.jk.book_tracker.data.local.database.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.jk.book_tracker.domain.Tag
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "tags")
data class TagEntity(
    @PrimaryKey val id: String,
    val title: String,
)

fun TagEntity.toDomain(): Tag = Tag(
    id = id,
    title = title,
)

fun Tag.toEntity(): TagEntity = TagEntity(
    id = id,
    title = title,
)
