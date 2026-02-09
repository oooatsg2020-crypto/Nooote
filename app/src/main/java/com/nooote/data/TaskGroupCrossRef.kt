package com.nooote.data

import androidx.room.Entity

@Entity(primaryKeys = ["taskId", "groupId"], tableName = "task_group_cross_ref")
data class TaskGroupCrossRef(
    val taskId: Long,
    val groupId: Long
)
