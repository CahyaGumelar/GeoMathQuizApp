package com.cahyagumelar.geomathquiz.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.cahyagumelar.geomathquiz.R
import com.cahyagumelar.geomathquiz.data.database.AppDatabase
import com.cahyagumelar.geomathquiz.data.entity.User
import com.cahyagumelar.geomathquiz.data.repository.UserRepository
import com.cahyagumelar.geomathquiz.databinding.ActivityRegisterBinding
import com.cahyagumelar.geomathquiz.viewmodel.AuthViewModel

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    private val viewModel: AuthViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val database = AppDatabase.getDatabase(applicationContext)
                val repository = UserRepository(database.userDao())
                @Suppress("UNCHECKED_CAST")
                return AuthViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.btnRegister.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val name = binding.etName.text.toString().trim()
            val ageText = binding.etAge.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (username.isEmpty() || name.isEmpty() || ageText.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_empty_fields), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val age = ageText.toIntOrNull() ?: 0
            if (age <= 0) {
                Toast.makeText(this, "Usia harus valid!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = User(
                username = username,
                name = name,
                age = age,
                password = password
            )

            viewModel.register(user)
        }

        binding.tvLoginLink.setOnClickListener {
            finish()
        }
    }

    private fun observeViewModel() {
        viewModel.registerResult.observe(this) { result ->
            when (result) {
                is AuthViewModel.AuthResult.Success -> {
                    Toast.makeText(this, getString(R.string.success_register), Toast.LENGTH_SHORT).show()
                    finish()
                }
                is AuthViewModel.AuthResult.Error -> {
                    Toast.makeText(this, result.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}