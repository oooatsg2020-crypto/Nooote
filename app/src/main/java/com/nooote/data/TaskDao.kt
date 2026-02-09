package com.nooote.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Transaction
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun observeTasksByCreated(): Flow<List<TaskWithDetails>>

    @Transaction
    @Query("SELECT * FROM tasks ORDER BY dueAt ASC")
    fun observeTasksByDue(): Flow<List<TaskWithDetails>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTask(taskId: Long): TaskWithDetails?

    @Insert
    suspend fun insertTask(task: TaskEntity): Long

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Query("DELETE FROM tasks WHERE id = :taskId")
    suspend fun deleteTask(taskId: Long)

    @Query("DELETE FROM task_group_cross_ref WHERE taskId = :taskId")
    suspend fun deleteTaskGroupRefs(taskId: Long)

    @Query("DELETE FROM task_hashtag_cross_ref WHERE taskId = :taskId")
    suspend fun deleteTaskHashtagRefs(taskId: Long)

    @Insert
    suspend fun insertTaskGroupRefs(refs: List<TaskGroupCrossRef>)

    @Insert
    suspend fun insertTaskHashtagRefs(refs: List<TaskHashtagCrossRef>)
}
