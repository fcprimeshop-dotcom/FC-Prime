package com.example.ui.auth

import android.app.Application
import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.FirebaseAuthRepository
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class AuthUiState {
    object Idle : AuthUiState()
    object Loading : AuthUiState()
    data class Success(val user: FirebaseUser?, val email: String, val name: String) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val firebaseAuthRepository = FirebaseAuthRepository(application)
    private val _authState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val authState: StateFlow<AuthUiState> = _authState.asStateFlow()

    val currentFirebaseUser: FirebaseUser?
        get() = firebaseAuthRepository.currentUser

    fun signInWithEmail(
        email: String,
        password: String,
        onSuccess: (String, String) -> Unit,
        onError: (String) -> Unit
    ) {
        if (email.isBlank() || password.isBlank()) {
            onError("Por favor, preencha o e-mail e a senha.")
            return
        }

        _authState.value = AuthUiState.Loading

        viewModelScope.launch {
            val result = firebaseAuthRepository.signInWithEmail(email.trim(), password)
            result.onSuccess { user ->
                val name = user.displayName ?: user.email?.substringBefore("@")?.replace(".", " ") ?: "Fiel Católico"
                val userEmail = user.email ?: email
                _authState.value = AuthUiState.Success(user, userEmail, name)
                onSuccess(userEmail, name)
            }.onFailure { exception ->
                val errorMsg = exception.localizedMessage ?: "Erro ao realizar login com e-mail no Firebase."
                _authState.value = AuthUiState.Error(errorMsg)
                onError(errorMsg)
            }
        }
    }

    fun registerWithEmail(
        name: String,
        email: String,
        password: String,
        onSuccess: (String, String) -> Unit,
        onError: (String) -> Unit
    ) {
        if (email.isBlank() || password.isBlank()) {
            onError("Por favor, preencha todos os campos do cadastro.")
            return
        }

        _authState.value = AuthUiState.Loading

        viewModelScope.launch {
            val result = firebaseAuthRepository.registerWithEmail(email.trim(), password, name.trim())
            result.onSuccess { user ->
                val userName = if (name.isNotBlank()) name else user.displayName ?: "Fiel Católico"
                val userEmail = user.email ?: email
                _authState.value = AuthUiState.Success(user, userEmail, userName)
                onSuccess(userEmail, userName)
            }.onFailure { exception ->
                val errorMsg = exception.localizedMessage ?: "Erro ao criar nova conta no Firebase."
                _authState.value = AuthUiState.Error(errorMsg)
                onError(errorMsg)
            }
        }
    }

    fun signInWithGoogle(
        context: Context,
        webClientId: String = "100000000000-example.apps.googleusercontent.com",
        onSuccess: (String, String) -> Unit,
        onError: (String) -> Unit
    ) {
        _authState.value = AuthUiState.Loading

        viewModelScope.launch {
            try {
                val credentialManager = CredentialManager.create(context)
                val googleIdOption = GetGoogleIdOption.Builder()
                    .setFilterByAuthorizedAccounts(false)
                    .setServerClientId(webClientId)
                    .setAutoSelectEnabled(false)
                    .build()

                val request = GetCredentialRequest.Builder()
                    .addCredentialOption(googleIdOption)
                    .build()

                val result = credentialManager.getCredential(context = context, request = request)
                val credential = result.credential

                if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                    val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                    val idToken = googleIdTokenCredential.idToken

                    val firebaseResult = firebaseAuthRepository.signInWithGoogleCredential(idToken)
                    firebaseResult.onSuccess { user ->
                        val name = user.displayName ?: googleIdTokenCredential.displayName ?: "Fiel Católico"
                        val email = user.email ?: googleIdTokenCredential.id
                        _authState.value = AuthUiState.Success(user, email, name)
                        onSuccess(email, name)
                    }.onFailure { error ->
                        val errorMsg = error.localizedMessage ?: "Erro na verificação do token Google no Firebase."
                        _authState.value = AuthUiState.Error(errorMsg)
                        onError(errorMsg)
                    }
                } else if (credential is GoogleIdTokenCredential) {
                    val firebaseResult = firebaseAuthRepository.signInWithGoogleCredential(credential.idToken)
                    firebaseResult.onSuccess { user ->
                        val name = user.displayName ?: credential.displayName ?: "Fiel Católico"
                        val email = user.email ?: credential.id
                        _authState.value = AuthUiState.Success(user, email, name)
                        onSuccess(email, name)
                    }.onFailure { error ->
                        val errorMsg = error.localizedMessage ?: "Erro na verificação do token Google no Firebase."
                        _authState.value = AuthUiState.Error(errorMsg)
                        onError(errorMsg)
                    }
                } else {
                    _authState.value = AuthUiState.Error("Tipo de credencial de login do Google não suportada.")
                    onError("Tipo de credencial de login do Google não suportada.")
                }
            } catch (e: GetCredentialException) {
                val errorMsg = "Solicitação de login do Google: ${e.localizedMessage}"
                _authState.value = AuthUiState.Error(errorMsg)
                onError(errorMsg)
            } catch (e: Exception) {
                val errorMsg = e.localizedMessage ?: "Não foi possível completar a entrada via Google."
                _authState.value = AuthUiState.Error(errorMsg)
                onError(errorMsg)
            }
        }
    }

    fun signOut() {
        firebaseAuthRepository.signOut()
        _authState.value = AuthUiState.Idle
    }
}
