package com.example.smartstudentplanner.ui.tasks

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.R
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

        binding.editTaskSave.setOnClickListener {
            showMessage(getString(R.string.toast_task_saved))
        }
        binding.editTaskPrimaryAction.setOnClickListener {
            showMessage(getString(R.string.toast_task_added))
        }
        binding.editTaskDueDateRow.setOnClickListener {
            showMessage(getString(R.string.toast_date_picker))
        }
        binding.editTaskReminderRow.setOnClickListener {
            binding.editTaskReminderSwitch.toggle()
        }
        binding.chipAddSubject.setOnClickListener {
            showMessage(getString(R.string.toast_custom_subject))
        }
        listOf(binding.chipMath, binding.chipHistory, binding.chipAssignment).forEach { chip ->
            chip.setOnClickListener {
                showMessage(getString(R.string.toast_feature_coming_soon))
            }
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
