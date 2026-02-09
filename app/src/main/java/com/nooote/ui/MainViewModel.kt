package com.nooote.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.nooote.data.TaskRepository
import com.nooote.data.TaskWithDetails

class MainViewModel(private val repository: TaskRepository) : ViewModel() {
    enum class SortMode { CREATED, DUE }

    private val tasksByCreated = repository.observeTasksByCreated().asLiveData()
    private val tasksByDue = repository.observeTasksByDue().asLiveData()

    private var sortMode = SortMode.CREATED
    private var groupFilter: String? = null
    private var hashtagFilter: String? = null

    private val _tasks = MediatorLiveData<List<TaskWithDetails>>()
    val tasks: LiveData<List<TaskWithDetails>> = _tasks

    init {
        _tasks.addSource(tasksByCreated) { updateTasks() }
        _tasks.addSource(tasksByDue) { updateTasks() }
    }

    fun setSortMode(mode: SortMode) {
        sortMode = mode
        updateTasks()
    }

    fun setFilters(group: String?, hashtag: String?) {
        groupFilter = group?.trim()?.takeIf { it.isNotBlank() }
        hashtagFilter = hashtag?.trim()?.removePrefix("#")?.takeIf { it.isNotBlank() }
        updateTasks()
    }

    private fun updateTasks() {
        val source = when (sortMode) {
            SortMode.CREATED -> tasksByCreated.value
            SortMode.DUE -> tasksByDue.value
        } ?: emptyList()

        val filtered = source.filter { task ->
            val matchesGroup = groupFilter?.let { filter ->
                task.groups.any { it.name.equals(filter, ignoreCase = true) }
            } ?: true
            val matchesHashtag = hashtagFilter?.let { filter ->
                task.hashtags.any { it.name.equals(filter, ignoreCase = true) }
            } ?: true
            matchesGroup && matchesHashtag
        }
        _tasks.value = filtered
    }
}
