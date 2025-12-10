package com.example.taskmanagerapp.worker

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.example.taskmanagerapp.util.NotificationUtil

class ReminderWorker(private val context: Context, params: WorkerParameters) : Worker(context, params){
    override fun doWork(): Result {
        val title = inputData.getString("title") ?: "Task Reminder"
        NotificationUtil.showNotification(context, title)
        return Result.success()
    }
}