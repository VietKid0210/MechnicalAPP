package com.example.mechanicalapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "thread_table")
data class ThreadEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,      // Ví dụ: "Ren M2"
    val pitch: Double,     // Bước ren
    val diameter: Double   // Đường kính ren
)
