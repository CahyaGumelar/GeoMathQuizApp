package com.cahyagumelar.geomathquiz.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.cahyagumelar.geomathquiz.databinding.ActivityMainBinding
import com.cahyagumelar.geomathquiz.ui.about.AboutActivity
import com.cahyagumelar.geomathquiz.ui.auth.LoginActivity
import com.cahyagumelar.geomathquiz.ui.highscore.HighScoreActivity
import com.cahyagumelar.geomathquiz.ui.materi.MateriActivity
import com.cahyagumelar.geomathquiz.ui.quiz.QuizCategoryActivity
import com.cahyagumelar.geomathquiz.utils.SessionManager

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        setupUI()
        setupListeners()
    }

    private fun setupUI() {
        val name = sessionManager.getName()
        binding.tvWelcome.text = "Halo, $name! ✨"
    }

    private fun setupListeners() {
        binding.cardQuiz.setOnClickListener {
            startActivity(Intent(this, QuizCategoryActivity::class.java))
        }

        binding.cardMateri.setOnClickListener {
            startActivity(Intent(this, MateriActivity::class.java))
        }

        binding.cardHighScore.setOnClickListener {
            startActivity(Intent(this, HighScoreActivity::class.java))
        }

        binding.cardAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            showLogoutDialog()
        }
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi")
            .setMessage("Apakah Anda yakin ingin keluar?")
            .setPositiveButton("Ya") { _, _ ->
                sessionManager.logout()
                val intent = Intent(this, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            }
            .setNegativeButton("Tidak", null)
            .show()
    }

    override fun onBackPressed() {
        AlertDialog.Builder(this)
            .setTitle("Keluar Aplikasi")
            .setMessage("Apakah Anda yakin ingin keluar dari aplikasi?")
            .setPositiveButton("Ya") { _, _ ->
                finishAffinity()
            }
            .setNegativeButton("Tidak", null)
            .show()
    }
}