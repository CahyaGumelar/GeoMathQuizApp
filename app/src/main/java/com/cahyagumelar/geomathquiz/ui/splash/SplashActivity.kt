package com.cahyagumelar.geomathquiz.ui.splash

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.cahyagumelar.geomathquiz.databinding.ActivitySplashBinding
import com.cahyagumelar.geomathquiz.ui.auth.LoginActivity
import com.cahyagumelar.geomathquiz.ui.main.MainActivity
import com.cahyagumelar.geomathquiz.utils.SessionManager

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        binding.btnStart.setOnClickListener {
            navigateToNextScreen()
        }

        // Auto navigate after 2 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            if (!isFinishing) {
                navigateToNextScreen()
            }
        }, 2000)
    }

    private fun navigateToNextScreen() {
        val intent = if (sessionManager.isLoggedIn()) {
            Intent(this, MainActivity::class.java)
        } else {
            Intent(this, LoginActivity::class.java)
        }
        startActivity(intent)
        finish()
    }
}