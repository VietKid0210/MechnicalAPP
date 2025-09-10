package com.example.mechanicalapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity   // dùng AppCompatActivity thay ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.example.mechanicalapp.R
import com.example.mechanicalapp.data.AppDatabase
import com.example.mechanicalapp.data.ThreadEntity
import com.example.mechanicalapp.adapter.ThreadAdapter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ThreadAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = ThreadAdapter()
        recyclerView.adapter = adapter

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "thread_database"
        ).build()

        // Demo: thêm dữ liệu mẫu
        CoroutineScope(Dispatchers.IO).launch {
            db.threadDao().insertThread(ThreadEntity(name = "Ren M2", pitch = 0.4, diameter = 2.0))
            db.threadDao().insertThread(ThreadEntity(name = "Ren M3", pitch = 0.5, diameter = 3.0))
            val list = db.threadDao().getAllThreads()

            runOnUiThread {
                adapter.submitList(list)
            }
        }
    }
}
