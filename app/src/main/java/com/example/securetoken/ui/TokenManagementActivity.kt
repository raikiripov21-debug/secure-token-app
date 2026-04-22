package com.example.securetoken.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.securetoken.R
import com.example.securetoken.data.SecureTokenStorage
import com.example.securetoken.databinding.ActivityTokenManagementBinding
import com.google.android.material.snackbar.Snackbar

class TokenManagementActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTokenManagementBinding
    private lateinit var storage: SecureTokenStorage

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTokenManagementBinding.inflate(layoutInflater)
        setContentView(binding.root)

        storage = SecureTokenStorage(this)

        binding.btnSaveToken.setOnClickListener {
            val token = binding.etToken.text?.toString()?.trim().orEmpty()
            if (token.isEmpty()) {
                snack(getString(R.string.msg_token_empty))
                return@setOnClickListener
            }
            storage.saveToken(token)
            binding.etToken.text?.clear()
            snack(getString(R.string.msg_token_saved))
        }

        binding.btnClearToken.setOnClickListener {
            storage.clearToken()
            binding.etToken.text?.clear()
            snack(getString(R.string.msg_token_cleared))
        }
    }

    private fun snack(text: String) {
        Snackbar.make(binding.root, text, Snackbar.LENGTH_SHORT).show()
    }
}
