package com.jk.book_tracker.data.repository

import com.jk.book_tracker.data.local.database.dao.TagDao
import com.jk.book_tracker.data.local.database.entity.toDomain
import com.jk.book_tracker.data.local.database.entity.toEntity
import com.jk.book_tracker.domain.Tag
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TagRepository @Inject constructor(
    private val dao: TagDao
) {
    val tags: Flow<List<Tag>> = dao.getTags().map { list ->
        list.map { it.toDomain() }
    }

    suspend fun getAllTags(): List<Tag> {
        return dao.getTags().first().map { it.toDomain() }
    }

    suspend fun addTag(tag: Tag) {
        dao.addTag(tag.toEntity())
    }

    suspend fun addTags(tags: List<Tag>) {
        dao.addTags(tags.map { it.toEntity() })
    }

    suspend fun deleteTag(tagId: String) {
        dao.deleteTagByTagId(tagId)
    }
}