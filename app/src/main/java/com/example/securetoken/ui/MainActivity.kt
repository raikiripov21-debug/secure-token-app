package com.example.securetoken.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.securetoken.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConfigureToken.setOnClickListener {
            startActivity(Intent(this, TokenManagementActivity::class.java))
        }

        binding.btnRunSecureAction.setOnClickListener {
            startActivity(Intent(this, SecureActionActivity::class.java))
        }
    }
}
