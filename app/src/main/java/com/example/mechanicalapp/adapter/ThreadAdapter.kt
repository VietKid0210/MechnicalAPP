package com.example.mechanicalapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.mechanicalapp.R
import com.example.mechanicalapp.data.ThreadEntity

class ThreadAdapter : ListAdapter<ThreadEntity, ThreadAdapter.ThreadViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ThreadViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_thread, parent, false)
        return ThreadViewHolder(view)
    }

    override fun onBindViewHolder(holder: ThreadViewHolder, position: Int) {
        val thread = getItem(position)
        holder.bind(thread)
    }

    class ThreadViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvName)
        private val tvPitch: TextView = itemView.findViewById(R.id.tvPitch)
        private val tvDiameter: TextView = itemView.findViewById(R.id.tvDiameter)

        fun bind(thread: ThreadEntity) {
            tvName.text = thread.name
            tvPitch.text = "Pitch: ${thread.pitch}"
            tvDiameter.text = "Diameter: ${thread.diameter} mm"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ThreadEntity>() {
        override fun areItemsTheSame(oldItem: ThreadEntity, newItem: ThreadEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ThreadEntity, newItem: ThreadEntity): Boolean {
            return oldItem == newItem
        }
    }
}
