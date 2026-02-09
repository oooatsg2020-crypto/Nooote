package com.nooote.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(
    private val taskDao: TaskDao,
    private val groupDao: GroupDao,
    private val hashtagDao: HashtagDao
) {
    fun observeTasksByCreated(): Flow<List<TaskWithDetails>> = taskDao.observeTasksByCreated()

    fun observeTasksByDue(): Flow<List<TaskWithDetails>> = taskDao.observeTasksByDue()

    suspend fun getTask(taskId: Long): TaskWithDetails? = taskDao.getTask(taskId)

    suspend fun insertTask(
        title: String,
        description: String,
        createdAt: Long,
        dueAt: Long?,
        groups: List<String>,
        hashtags: List<String>
    ) {
        val taskId = taskDao.insertTask(
            TaskEntity(
                title = title,
                description = description,
                createdAt = createdAt,
                dueAt = dueAt
            )
        )
        upsertRelations(taskId, groups, hashtags)
    }

    suspend fun updateTask(
        taskId: Long,
        title: String,
        description: String,
        createdAt: Long,
        dueAt: Long?,
        groups: List<String>,
        hashtags: List<String>
    ) {
        taskDao.updateTask(
            TaskEntity(
                id = taskId,
                title = title,
                description = description,
                createdAt = createdAt,
                dueAt = dueAt
            )
        )
        taskDao.deleteTaskGroupRefs(taskId)
        taskDao.deleteTaskHashtagRefs(taskId)
        upsertRelations(taskId, groups, hashtags)
    }

    private suspend fun upsertRelations(
        taskId: Long,
        groups: List<String>,
        hashtags: List<String>
    ) {
        val groupIds = groups.mapNotNull { name ->
            val trimmed = name.trim()
            if (trimmed.isBlank()) return@mapNotNull null
            groupDao.findByName(trimmed)?.id ?: groupDao.insertGroup(GroupEntity(name = trimmed))
        }
        val hashtagIds = hashtags.mapNotNull { name ->
            val trimmed = name.trim().removePrefix("#")
            if (trimmed.isBlank()) return@mapNotNull null
            hashtagDao.findByName(trimmed)?.id ?: hashtagDao.insertHashtag(HashtagEntity(name = trimmed))
        }
        if (groupIds.isNotEmpty()) {
            taskDao.insertTaskGroupRefs(groupIds.map { TaskGroupCrossRef(taskId = taskId, groupId = it) })
        }
        if (hashtagIds.isNotEmpty()) {
            taskDao.insertTaskHashtagRefs(hashtagIds.map { TaskHashtagCrossRef(taskId = taskId, hashtagId = it) })
        }
    }

    suspend fun deleteTask(taskId: Long) {
        taskDao.deleteTaskGroupRefs(taskId)
        taskDao.deleteTaskHashtagRefs(taskId)
        taskDao.deleteTask(taskId)
    }
}
