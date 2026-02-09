package com.nooote.data

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class TaskWithDetails(
    @Embedded val task: TaskEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = TaskGroupCrossRef::class,
            parentColumn = "taskId",
            entityColumn = "groupId"
        )
    )
    val groups: List<GroupEntity>,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = TaskHashtagCrossRef::class,
            parentColumn = "taskId",
            entityColumn = "hashtagId"
        )
    )
    val hashtags: List<HashtagEntity>
)
