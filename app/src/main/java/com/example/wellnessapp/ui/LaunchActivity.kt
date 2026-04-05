package com.example.wellnessapp.ui.launch

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.wellnessapp.MainActivity
import com.example.wellnessapp.R

class LaunchActivity : AppCompatActivity() {
    private val splashDelayMs = 2000L // 2 seconds

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_launch)

        // After delay navigate to MainActivity (or OnboardingActivity if you implement)
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this@LaunchActivity, MainActivity::class.java)
            startActivity(intent)
            finish()
        }, splashDelayMs)
    }
}
