package com.example.smartstudentplanner.ui.schedule

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.databinding.ActivityScheduleBinding

class ScheduleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityScheduleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityScheduleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets()
        setupInteractions()
    }

    private fun applySystemInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.scheduleRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupInteractions() {
        binding.scheduleFab.setOnClickListener {
            Toast.makeText(this, "Add schedule coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.scheduleMenuButton.setOnClickListener {
            Toast.makeText(this, "Navigation drawer coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.scheduleNotificationsButton.setOnClickListener {
            Toast.makeText(this, "Notifications coming soon", Toast.LENGTH_SHORT).show()
        }
        listOf(
            binding.tabMonday,
            binding.tabTuesday,
            binding.tabWednesday,
            binding.tabThursday,
            binding.tabFriday,
            binding.tabSaturday,
            binding.tabSunday
        ).forEach { tab ->
            tab.setOnClickListener {
                Toast.makeText(this, "${tab.text} schedule coming soon", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
