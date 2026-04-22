package com.example.securetoken.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.securetoken.data.SecureTokenStorage
import com.example.securetoken.network.ApiClient
import com.google.gson.GsonBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed class SecureActionState {
    object Idle : SecureActionState()
    object Loading : SecureActionState()
    data class NoToken(val message: String) : SecureActionState()
    data class Success(val response: String) : SecureActionState()
    data class Error(val message: String) : SecureActionState()
}

class SecureActionViewModel(app: Application) : AndroidViewModel(app) {

    private val storage = SecureTokenStorage(app)
    private val gson = GsonBuilder().setPrettyPrinting().create()

    val state = MutableLiveData<SecureActionState>(SecureActionState.Idle)

    fun runSecureAction() {
        val token = storage.getToken()
        if (token.isNullOrBlank()) {
            state.value = SecureActionState.NoToken("No hay token configurado. Configúralo primero.")
            return
        }

        state.value = SecureActionState.Loading
        viewModelScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    ApiClient.service.getHeaders("Bearer $token")
                }
                state.postValue(SecureActionState.Success(gson.toJson(response)))
            } catch (t: Throwable) {
                state.postValue(SecureActionState.Error(t.message ?: "Error desconocido"))
            }
        }
    }
}
