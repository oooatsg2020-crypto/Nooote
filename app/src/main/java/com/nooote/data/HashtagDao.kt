package com.nooote.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface HashtagDao {
    @Query("SELECT * FROM hashtags ORDER BY name ASC")
    fun observeHashtags(): Flow<List<HashtagEntity>>

    @Query("SELECT * FROM hashtags WHERE name = :name LIMIT 1")
    suspend fun findByName(name: String): HashtagEntity?

    @Insert
    suspend fun insertHashtag(hashtag: HashtagEntity): Long

    @Update
    suspend fun updateHashtag(hashtag: HashtagEntity)

    @Query("DELETE FROM hashtags WHERE id = :hashtagId")
    suspend fun deleteHashtag(hashtagId: Long)
}
