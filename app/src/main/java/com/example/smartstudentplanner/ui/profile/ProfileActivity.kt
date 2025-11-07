package com.example.smartstudentplanner.ui.profile

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.R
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
        binding.profileEditButton.setOnClickListener {
            showMessage(getString(R.string.toast_profile_edit))
        }

        binding.profileDarkModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            val mode = if (isChecked) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
            AppCompatDelegate.setDefaultNightMode(mode)
        }

        binding.profileItemNotifications.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
        binding.profileItemSecurity.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
        binding.profileItemLanguage.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
        binding.profileItemSupport.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
        binding.profileItemLogout.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
