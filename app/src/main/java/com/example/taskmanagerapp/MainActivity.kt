package com.example.taskmanagerapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.taskmanagerapp.data.TaskDatabase
import com.example.taskmanagerapp.data.TaskRepository
import com.example.taskmanagerapp.databinding.ActivityMainBinding
import com.example.taskmanagerapp.ui.AddTaskActivity
import com.example.taskmanagerapp.ui.TaskAdapter
import com.example.taskmanagerapp.ui.TaskViewModel
import kotlinx.coroutines.flow.collectLatest

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TaskAdapter
    private lateinit var viewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        val dao = TaskDatabase.getInstance(this).getTaskDao()
        val repo = TaskRepository(dao)
        viewModel = TaskViewModel(repo)

        adapter = TaskAdapter { viewModel.deleteTask(it) }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddTaskActivity::class.java))
        }

        lifecycleScope.launchWhenStarted {
            viewModel.tasks.collectLatest { list ->
                adapter.submitList(list)
            }
        }
    }
}