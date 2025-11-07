package com.example.smartstudentplanner.ui.tasks

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.R
import com.example.smartstudentplanner.databinding.ActivityTasksBinding

class TasksActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTasksBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTasksBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets()
        setupInteractions()
    }

    private fun applySystemInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.tasksRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupInteractions() {
        binding.tasksFab.setOnClickListener {
            startActivity(Intent(this, EditTaskActivity::class.java))
        }
        binding.taskSearchButton.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
        binding.taskFilterButton.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
        setupTaskCards()
    }

    private fun setupTaskCards() {
        handleTaskCard(
            binding.taskCardHigh,
            binding.taskCheckboxHigh,
            binding.taskHighTitle.text
        )
        handleTaskCard(
            binding.taskCardMedium,
            binding.taskCheckboxMedium,
            binding.taskMediumTitle.text
        )
        handleTaskCard(
            binding.taskCardLow,
            binding.taskCheckboxLow,
            binding.taskLowTitle.text
        )
    }

    private fun handleTaskCard(
        card: com.google.android.material.card.MaterialCardView,
        checkBox: com.google.android.material.checkbox.MaterialCheckBox,
        title: CharSequence?
    ) {
        card.setOnClickListener {
            showMessage(getString(R.string.toast_edit_task, title ?: ""))
            startActivity(Intent(this, EditTaskActivity::class.java))
        }
        checkBox.setOnCheckedChangeListener { _, isChecked ->
            val message = if (isChecked) {
                getString(R.string.toast_task_complete, title ?: "")
            } else {
                getString(R.string.toast_task_incomplete, title ?: "")
            }
            showMessage(message)
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
