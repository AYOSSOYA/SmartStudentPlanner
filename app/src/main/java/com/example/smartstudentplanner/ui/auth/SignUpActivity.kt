package com.example.smartstudentplanner.ui.auth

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
}
