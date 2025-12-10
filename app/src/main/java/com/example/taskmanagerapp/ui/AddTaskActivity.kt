package com.example.taskmanagerapp.ui

import android.app.TimePickerDialog
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.taskmanagerapp.R
import com.example.taskmanagerapp.data.Task
import com.example.taskmanagerapp.data.TaskDatabase
import com.example.taskmanagerapp.data.TaskRepository
import com.example.taskmanagerapp.databinding.ActivityAddTaskBinding
import com.example.taskmanagerapp.worker.ReminderWorker
import java.util.Calendar
import java.util.concurrent.TimeUnit

class AddTaskActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddTaskBinding
    private lateinit var viewModel: TaskViewModel

    private var selectedTime = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        val dao = TaskDatabase.getInstance(this).getTaskDao()
        val repo = TaskRepository(dao)
        viewModel = TaskViewModel(repo)

        binding.tvTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            TimePickerDialog(
                this,{_, h, m ->
                    calendar.set(Calendar.HOUR_OF_DAY, h)
                    calendar.set(Calendar.MINUTE, m)
                    calendar.set(Calendar.SECOND, 0)
                    selectedTime = calendar.timeInMillis
                    binding.tvTime.text = calendar.time.toString()
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false
            ).show()
        }

        binding.btnAdd.setOnClickListener {
            val title = binding.etTitle.text.toString()

            val task = Task(title = title, timeInMillis = selectedTime)
            viewModel.addTask(task)

            scheduleReminder(title, selectedTime)
            finish()
        }
    }

    private fun scheduleReminder(title: String, time: Long) {
        val delay = time - System.currentTimeMillis()

        val data = workDataOf("title" to title)

        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(data)
            .build()

        WorkManager.getInstance(this).enqueue(request)
    }

}