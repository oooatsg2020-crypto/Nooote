package com.nooote.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nooote.data.NoooteDatabase
import com.nooote.data.TaskRepository
import com.nooote.data.TaskWithDetails
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.launch

class TaskEditorViewModel(
    private val repository: TaskRepository,
    private val database: NoooteDatabase
) : ViewModel() {
    private val _task = MutableLiveData<TaskWithDetails?>()
    val task: LiveData<TaskWithDetails?> = _task

    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    fun loadTask(taskId: Long) {
        viewModelScope.launch {
            _task.postValue(repository.getTask(taskId))
        }
    }

    fun saveTask(
        taskId: Long?,
        titleInput: String,
        description: String,
        dueDateInput: String,
        groupsInput: String,
        hashtagsInput: String
    ) {
        viewModelScope.launch {
            val generatedTitle = generateTitle(description, titleInput)
            val dueAt = dueDateInput.trim().takeIf { it.isNotBlank() }?.let { parseDate(it) }
            val groups = groupsInput.split(",").map { it.trim() }.filter { it.isNotBlank() }
            val hashtags = hashtagsInput.split(",").map { it.trim() }.filter { it.isNotBlank() }

            if (taskId == null) {
                repository.insertTask(
                    title = generatedTitle,
                    description = description,
                    createdAt = System.currentTimeMillis(),
                    dueAt = dueAt,
                    groups = groups,
                    hashtags = hashtags
                )
            } else {
                val existing = repository.getTask(taskId)
                val createdAt = existing?.task?.createdAt ?: System.currentTimeMillis()
                repository.updateTask(
                    taskId = taskId,
                    title = generatedTitle,
                    description = description,
                    createdAt = createdAt,
                    dueAt = dueAt,
                    groups = groups,
                    hashtags = hashtags
                )
            }
        }
    }

    fun deleteTask(taskId: Long) {
        viewModelScope.launch {
            repository.deleteTask(taskId)
        }
    }

    private fun parseDate(input: String): Long {
        val date = LocalDate.parse(input, formatter)
        return date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
    }

    private fun generateTitle(description: String, titleInput: String): String {
        val trimmedTitle = titleInput.trim()
        if (trimmedTitle.isNotBlank()) return trimmedTitle
        val trimmedDescription = description.trim()
        return if (trimmedDescription.length <= 30) {
            trimmedDescription
        } else {
            trimmedDescription.substring(0, 30) + "..."
        }
    }
}
