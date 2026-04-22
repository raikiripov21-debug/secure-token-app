package com.example.securetoken.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.securetoken.databinding.ActivitySecureActionBinding
import com.google.android.material.snackbar.Snackbar

class SecureActionActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecureActionBinding
    private val vm: SecureActionViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecureActionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnExecute.setOnClickListener { vm.runSecureAction() }

        vm.state.observe(this) { state ->
            when (state) {
                is SecureActionState.Idle -> {
                    binding.progress.visibility = android.view.View.GONE
                    binding.tvResult.text = "Pulsa “Ejecutar” para enviar el token a httpbin.org/headers"
                }
                is SecureActionState.Loading -> {
                    binding.progress.visibility = android.view.View.VISIBLE
                    binding.tvResult.text = "Ejecutando acción segura…"
                }
                is SecureActionState.NoToken -> {
                    binding.progress.visibility = android.view.View.GONE
                    binding.tvResult.text = state.message
                    Snackbar.make(binding.root, state.message, Snackbar.LENGTH_LONG).show()
                }
                is SecureActionState.Success -> {
                    binding.progress.visibility = android.view.View.GONE
                    binding.tvResult.text = "Respuesta del servidor:\n\n${state.response}"
                    Snackbar.make(binding.root, "Solicitud completada", Snackbar.LENGTH_SHORT).show()
                }
                is SecureActionState.Error -> {
                    binding.progress.visibility = android.view.View.GONE
                    binding.tvResult.text = "Error: ${state.message}"
                    Snackbar.make(binding.root, "Error: ${state.message}", Snackbar.LENGTH_LONG).show()
                }
            }
        }
    }
}
