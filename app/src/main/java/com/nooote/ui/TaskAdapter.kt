package com.nooote.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nooote.R
import com.nooote.data.TaskWithDetails
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TaskAdapter(
    private val onClick: (TaskWithDetails) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    private val items = mutableListOf<TaskWithDetails>()
    private val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    fun submitList(tasks: List<TaskWithDetails>) {
        items.clear()
        items.addAll(tasks)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.task_title)
        private val description: TextView = itemView.findViewById(R.id.task_description)
        private val meta: TextView = itemView.findViewById(R.id.task_meta)

        fun bind(item: TaskWithDetails) {
            title.text = item.task.title
            description.text = item.task.description
            val created = formatter.format(Date(item.task.createdAt))
            val due = item.task.dueAt?.let { formatter.format(Date(it)) } ?: "—"
            val groupNames = item.groups.joinToString(", ") { it.name }
            val hashtagNames = item.hashtags.joinToString(" ") { "#${it.name}" }
            meta.text = "Создано: $created | Выполнить: $due\nГруппы: $groupNames\nХэштеги: $hashtagNames"
            itemView.setOnClickListener { onClick(item) }
        }
    }
}
