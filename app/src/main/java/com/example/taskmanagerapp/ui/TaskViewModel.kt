package com.example.taskmanagerapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanagerapp.data.Task
import com.example.taskmanagerapp.data.TaskRepository
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: TaskRepository) : ViewModel(){
    val tasks = repository.tasks

    fun addTask(task: Task){
        viewModelScope.launch { repository.addTask(task) }
    }

    fun deleteTask(task: Task){
        viewModelScope.launch { repository.deleteTask(task) }
    }
}