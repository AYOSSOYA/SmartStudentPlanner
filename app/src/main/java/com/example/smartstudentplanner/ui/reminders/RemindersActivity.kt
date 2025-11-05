package com.example.smartstudentplanner.ui.reminders

import android.graphics.Paint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.databinding.ActivityRemindersBinding

class RemindersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRemindersBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRemindersBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets()
        initializeCompletedState()
        setupInteractions()
    }

    private fun applySystemInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.remindersRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun initializeCompletedState() {
        binding.reminderWeekCheckboxTwo.isChecked = true
        listOf(
            binding.reminderWeekTitleTwo,
            binding.reminderWeekCourseTwo,
            binding.reminderWeekDueTwo
        ).forEach { textView ->
            textView.paintFlags = textView.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        }
    }

    private fun setupInteractions() {
        binding.remindersFab.setOnClickListener {
            Toast.makeText(this, "Add reminder coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.remindersMenuButton.setOnClickListener {
            Toast.makeText(this, "Navigation drawer coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.remindersFilterButton.setOnClickListener {
            Toast.makeText(this, "Filter reminders coming soon", Toast.LENGTH_SHORT).show()
        }
    }
}
