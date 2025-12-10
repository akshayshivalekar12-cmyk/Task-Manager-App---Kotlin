package com.example.taskmanagerapp.data

class TaskRepository(private val dao: TaskDao) {
    val tasks = dao.getTasks()

    suspend fun addTask(task: Task) = dao.insertTask(task)

    suspend fun deleteTask(task: Task) = dao.deleteTask(task)

}