package com.example.taskmanagerapp.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.taskmanagerapp.R

object NotificationUtil {
    private val CHANNEL_ID = "task_channel"

    fun showNotification(context: Context, title: String){
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE)
        as NotificationManager

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val channel = NotificationChannel(
                CHANNEL_ID, "Task Reminders",
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(title)
            .setSmallIcon(R.drawable.baseline_task_24)
            .build()

        manager.notify(System.currentTimeMillis().toInt(), notification)    }
}