package com.nooote.data

import androidx.room.Entity

@Entity(primaryKeys = ["taskId", "hashtagId"], tableName = "task_hashtag_cross_ref")
data class TaskHashtagCrossRef(
    val taskId: Long,
    val hashtagId: Long
)
