package com.nooote.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nooote.data.NoooteDatabase
import com.nooote.data.TaskRepository

class ViewModelFactory(context: Context) : ViewModelProvider.Factory {
    private val database = NoooteDatabase.getInstance(context)
    private val repository = TaskRepository(database.taskDao(), database.groupDao(), database.hashtagDao())

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(MainViewModel::class.java) -> MainViewModel(repository) as T
            modelClass.isAssignableFrom(TaskEditorViewModel::class.java) -> TaskEditorViewModel(repository, database) as T
            modelClass.isAssignableFrom(GroupsViewModel::class.java) -> GroupsViewModel(database.groupDao()) as T
            modelClass.isAssignableFrom(HashtagsViewModel::class.java) -> HashtagsViewModel(database.hashtagDao()) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
