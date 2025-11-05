package com.example.smartstudentplanner.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.R
import com.example.smartstudentplanner.databinding.ActivityHomeDashboardBinding
import com.example.smartstudentplanner.ui.profile.ProfileActivity
import com.example.smartstudentplanner.ui.reminders.RemindersActivity
import com.example.smartstudentplanner.ui.schedule.ScheduleActivity
import com.example.smartstudentplanner.ui.tasks.EditTaskActivity

class HomeDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets()
        setupBottomNavigation()
        setupListeners()
    }

    override fun onResume() {
        super.onResume()
        binding.homeBottomNavigation.selectedItemId = R.id.navigation_tasks
    }

    private fun applySystemInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.homeRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupListeners() {
        // Maps the Floating Action Button to the native edit task flow.
        binding.homeFab.setOnClickListener {
            startActivity(Intent(this, EditTaskActivity::class.java))
        }
    }

    private fun setupBottomNavigation() {
        binding.homeBottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_tasks -> true
                R.id.navigation_schedule -> {
                    startActivity(Intent(this, ScheduleActivity::class.java))
                    true
                }
                R.id.navigation_reminders -> {
                    startActivity(Intent(this, RemindersActivity::class.java))
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
        binding.homeBottomNavigation.setOnItemReselectedListener { item ->
            if (item.itemId == R.id.navigation_tasks) {
                binding.homeScroll.smoothScrollTo(0, 0)
            }
        }
    }
}
