package com.example.smartstudentplanner.ui.auth

import android.content.Intent
import android.graphics.text.LineBreaker
import android.os.Build
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.smartstudentplanner.R
import com.example.smartstudentplanner.databinding.ActivitySignUpBinding
import com.google.android.material.textfield.TextInputLayout

class SignUpActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignUpBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySystemInsets()
        applyTypographyTweaks()
        highlightLoginPrompt()
        setupListeners()
    }

    private fun applySystemInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.signUpRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun applyTypographyTweaks() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            binding.signUpSubtitle.justificationMode = LineBreaker.JUSTIFICATION_MODE_INTER_WORD
        }
    }

    // Highlights the "Log In" call-to-action within the secondary prompt.
    private fun highlightLoginPrompt() {
        val prompt = getString(R.string.sign_up_existing_account)
        val span = SpannableString(prompt)
        val keyword = "Log In"
        val start = prompt.indexOf(keyword)
        if (start >= 0) {
            val primaryColor = ContextCompat.getColor(this, R.color.brand_primary)
            span.setSpan(
                ForegroundColorSpan(primaryColor),
                start,
                start + keyword.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        binding.signInLink.text = span
    }

    private fun setupListeners() {
        binding.signInLink.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
        binding.signUpButton.setOnClickListener { attemptSignUp() }
        binding.signUpGoogleButton.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
        binding.signUpAppleButton.setOnClickListener {
            showMessage(getString(R.string.toast_feature_coming_soon))
        }
    }

    private fun attemptSignUp() {
        val fullName = binding.fullNameInput.text?.toString()?.trim().orEmpty()
        val email = binding.emailInput.text?.toString()?.trim().orEmpty()
        val password = binding.passwordInput.text?.toString()?.trim().orEmpty()
        val confirmPassword = binding.confirmPasswordInput.text?.toString()?.trim().orEmpty()

        val fullNameValid = fullName.isNotEmpty()
        val emailValid = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
        val passwordValid = password.length >= 6
        val passwordsMatch = passwordValid && password == confirmPassword

        setFieldError(
            binding.fullNameInputLayout,
            fullNameValid,
            if (fullNameValid) null else getString(R.string.validation_field_required)
        )
        setFieldError(
            binding.emailInputLayout,
            emailValid,
            if (emailValid) null else getString(R.string.validation_email_invalid)
        )
        setFieldError(
            binding.passwordInputLayout,
            passwordValid,
            if (passwordValid) null else getString(R.string.validation_password_short)
        )
        setFieldError(
            binding.confirmPasswordInputLayout,
            passwordsMatch,
            if (passwordsMatch) null else getString(R.string.validation_password_mismatch)
        )

        if (fullNameValid && emailValid && passwordsMatch) {
            showMessage(getString(R.string.sign_up_success_message, fullName))
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun setFieldError(layout: TextInputLayout, isValid: Boolean, message: String?) {
        layout.error = if (isValid) null else message
    }

    private fun showMessage(message: String) {
        android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show()
    }
}
