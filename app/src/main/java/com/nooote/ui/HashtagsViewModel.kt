package com.nooote.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.nooote.data.HashtagDao
import com.nooote.data.HashtagEntity
import kotlinx.coroutines.launch

class HashtagsViewModel(private val hashtagDao: HashtagDao) : ViewModel() {
    val hashtags = hashtagDao.observeHashtags().asLiveData()

    fun addHashtag(name: String) {
        val trimmed = name.trim().removePrefix("#")
        if (trimmed.isBlank()) return
        viewModelScope.launch {
            hashtagDao.insertHashtag(HashtagEntity(name = trimmed))
        }
    }

    fun deleteHashtag(id: Long) {
        viewModelScope.launch {
            hashtagDao.deleteHashtag(id)
        }
    }
}
