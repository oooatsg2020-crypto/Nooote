package com.nooote.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.nooote.data.GroupDao
import com.nooote.data.GroupEntity
import kotlinx.coroutines.launch

class GroupsViewModel(private val groupDao: GroupDao) : ViewModel() {
    val groups = groupDao.observeGroups().asLiveData()

    fun addGroup(name: String) {
        val trimmed = name.trim()
        if (trimmed.isBlank()) return
        viewModelScope.launch {
            groupDao.insertGroup(GroupEntity(name = trimmed))
        }
    }

    fun deleteGroup(id: Long) {
        viewModelScope.launch {
            groupDao.deleteGroup(id)
        }
    }
}
