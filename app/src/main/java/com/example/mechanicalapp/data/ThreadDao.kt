package com.example.mechanicalapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ThreadDao {
    @Insert
    suspend fun insertThread(thread: ThreadEntity)

    @Query("SELECT * FROM thread_table")
    suspend fun getAllThreads(): List<ThreadEntity>
}
