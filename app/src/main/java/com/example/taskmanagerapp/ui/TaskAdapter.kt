package com.example.taskmanagerapp.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmanagerapp.data.Task
import com.example.taskmanagerapp.databinding.ItemTaskBinding

class TaskAdapter(private val onDelete: (Task) -> Unit) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {
    private var list = emptyList<Task>()

    fun submitList(newList: List<Task>){
        list = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {
        return TaskViewHolder(ItemTaskBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        ))
    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {
        val task = list[position]
        holder.binding.tvTitle.text = task.title
        holder.binding.tvTime.text = java.util.Date(task.timeInMillis).toString()

        holder.binding.btnDelete.setOnClickListener { onDelete(task) }
    }

    override fun getItemCount() = list.size
    inner class TaskViewHolder(val binding: ItemTaskBinding): RecyclerView.ViewHolder(binding.root)
}