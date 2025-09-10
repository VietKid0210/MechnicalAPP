package com.example.mechanicalapp.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ThreadEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun threadDao(): ThreadDao
}
