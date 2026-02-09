package com.nooote.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        TaskEntity::class,
        GroupEntity::class,
        HashtagEntity::class,
        TaskGroupCrossRef::class,
        TaskHashtagCrossRef::class
    ],
    version = 1
)
abstract class NoooteDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun groupDao(): GroupDao
    abstract fun hashtagDao(): HashtagDao

    companion object {
        @Volatile private var instance: NoooteDatabase? = null

        fun getInstance(context: Context): NoooteDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    NoooteDatabase::class.java,
                    "nooote.db"
                ).build().also { instance = it }
            }
        }
    }
}
