package com.example.pr2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pr2.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        val savedLogin = sessionManager.getLogin()
        if (!savedLogin.isNullOrBlank()) {
            openMain(savedLogin)
            return
        }

        binding.btnLogin.setOnClickListener {
            val login = binding.editLogin.text.toString().trim()
            if (login.isEmpty()) {
                binding.inputLayoutLogin.error = getString(R.string.error_empty_username)
                return@setOnClickListener
            }
            binding.inputLayoutLogin.error = null
            sessionManager.saveLogin(login)
            openMain(login)
        }
    }

    private fun openMain(login: String) {
        val intent = Intent(this, MainActivity::class.java).apply {
            putExtra(MainActivity.EXTRA_LOGIN, login)
        }
        startActivity(intent)
        finish()
    }
}