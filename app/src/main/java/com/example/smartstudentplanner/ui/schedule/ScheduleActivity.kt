package com.example.smartstudentplanner.ui.schedule

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.R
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
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
        binding.scheduleMenuButton.setOnClickListener {
            openNavigationMenu()
        }
        binding.scheduleNotificationsButton.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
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
                showMessage(getString(R.string.toast_view_schedule_item, tab.text))
            }
        }

        binding.scheduleCardCalculus.setOnClickListener {
            showMessage(getString(R.string.toast_view_schedule_item, binding.scheduleCalculusTitle.text))
        }

        binding.scheduleCardPhysics.setOnClickListener {
            showMessage(getString(R.string.toast_view_schedule_item, binding.schedulePhysicsTitle.text))
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun openNavigationMenu() {
        showMessage(getString(R.string.toast_navigation_tasks))
    }
}
