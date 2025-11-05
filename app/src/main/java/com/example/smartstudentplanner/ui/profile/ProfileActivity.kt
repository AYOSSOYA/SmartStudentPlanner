package com.example.smartstudentplanner.ui.profile

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets()
        initializeUiState()
        setupInteractions()
    }

    private fun applySystemInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.profileRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun initializeUiState() {
        val uiMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        binding.profileDarkModeSwitch.isChecked = uiMode == Configuration.UI_MODE_NIGHT_YES
    }

    private fun setupInteractions() {
        binding.profileBackButton.setOnClickListener { finish() }

        binding.profileDarkModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            val mode = if (isChecked) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
            AppCompatDelegate.setDefaultNightMode(mode)
        }

        binding.profileItemNotifications.setOnClickListener {
            Toast.makeText(this, "Notification settings coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.profileItemSecurity.setOnClickListener {
            Toast.makeText(this, "Security settings coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.profileItemLanguage.setOnClickListener {
            Toast.makeText(this, "Language picker coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.profileItemSupport.setOnClickListener {
            Toast.makeText(this, "Help center coming soon", Toast.LENGTH_SHORT).show()
        }
        binding.profileItemLogout.setOnClickListener {
            Toast.makeText(this, "Logout coming soon", Toast.LENGTH_SHORT).show()
        }
    }
}
