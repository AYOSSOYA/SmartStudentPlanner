package com.example.smartstudentplanner.ui.tasks

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.databinding.ActivityEditTaskBinding

class EditTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditTaskBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityEditTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets()
        initializeUiState()
        setupListeners()
    }

    private fun applySystemInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.editTaskRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun initializeUiState() {
        binding.chipHistory.isChecked = true
    }

    private fun setupListeners() {
        binding.editTaskBackButton.setOnClickListener { finish() }

        val saveClick: (String) -> Unit = { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }

        binding.editTaskSave.setOnClickListener {
            saveClick("Task saved")
        }
        binding.editTaskPrimaryAction.setOnClickListener {
            saveClick("Task added")
        }
        binding.editTaskDueDateRow.setOnClickListener {
            Toast.makeText(this, "Date picker coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.editTaskReminderRow.setOnClickListener {
            binding.editTaskReminderSwitch.toggle()
        }
        binding.chipAddSubject.setOnClickListener {
            Toast.makeText(this, "Custom subjects coming soon", Toast.LENGTH_SHORT).show()
        }
    }
}
