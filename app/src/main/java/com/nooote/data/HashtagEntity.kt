package com.nooote.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hashtags")
data class HashtagEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String
)
