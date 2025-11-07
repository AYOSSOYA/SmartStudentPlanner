package com.example.smartstudentplanner.ui.reminders

import android.graphics.Paint
import android.os.Bundle
import android.widget.Toast
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.R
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
        updateStrikeThrough(
            listOf(
                binding.reminderWeekTitleTwo,
                binding.reminderWeekCourseTwo,
                binding.reminderWeekDueTwo
            ),
            true
        )
    }

    private fun setupInteractions() {
        binding.remindersFab.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
        binding.remindersMenuButton.setOnClickListener {
            openNavigationMenu()
        }
        binding.remindersFilterButton.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }

        setupReminderCard(
            binding.reminderTodayCard,
            binding.reminderTodayCheckbox,
            binding.reminderTodayTitle.text,
            emptyList()
        )
        setupReminderCard(
            binding.reminderWeekCardOne,
            binding.reminderWeekCheckboxOne,
            binding.reminderWeekTitleOne.text,
            emptyList()
        )
        setupReminderCard(
            binding.reminderWeekCardTwo,
            binding.reminderWeekCheckboxTwo,
            binding.reminderWeekTitleTwo.text,
            listOf(
                binding.reminderWeekTitleTwo,
                binding.reminderWeekCourseTwo,
                binding.reminderWeekDueTwo
            )
        )
    }

    private fun setupReminderCard(
        card: com.google.android.material.card.MaterialCardView,
        checkBox: com.google.android.material.checkbox.MaterialCheckBox,
        title: CharSequence?,
        strikeTargets: List<TextView>
    ) {
        card.setOnClickListener {
            showMessage(getString(R.string.toast_navigation_reminders))
        }
        checkBox.setOnCheckedChangeListener { _, isChecked ->
            val message = if (isChecked) {
                getString(R.string.toast_reminder_complete, title ?: "")
            } else {
                getString(R.string.toast_reminder_incomplete, title ?: "")
            }
            showMessage(message)
            updateStrikeThrough(strikeTargets, isChecked)
        }
    }

    private fun updateStrikeThrough(targets: List<TextView>, strike: Boolean) {
        targets.forEach { textView ->
            textView.paintFlags = if (strike) {
                textView.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                textView.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun openNavigationMenu() {
        showMessage(getString(R.string.toast_navigation_reminders))
    }
}
