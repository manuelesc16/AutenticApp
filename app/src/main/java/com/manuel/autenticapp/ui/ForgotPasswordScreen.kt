package com.manuel.autenticapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.manuel.autenticapp.viewmodel.AuthUiState
import com.manuel.autenticapp.viewmodel.AuthViewModel

@Composable
fun ForgotPasswordScreen(
    viewModel: AuthViewModel,
    onBack: () -> Unit
) {
    var email   by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        IconButton(onClick = { viewModel.resetState(); onBack() }) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
        }
        Text("Recuperar contraseña", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        Text(
            "Te enviaremos un correo para restablecer tu contraseña.",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))

        when (uiState) {
            is AuthUiState.EmailSent ->
                Text("✓ Correo enviado. Revisa tu bandeja.",
                    color = MaterialTheme.colorScheme.primary)
            is AuthUiState.Error ->
                Text((uiState as AuthUiState.Error).message,
                    color = MaterialTheme.colorScheme.error)
            else -> {}
        }
        Spacer(Modifier.height(8.dp))

        Button(
            onClick = { viewModel.sendPasswordReset(email) },
            enabled = email.isNotBlank() && uiState !is AuthUiState.Loading,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            if (uiState is AuthUiState.Loading)
                CircularProgressIndicator(Modifier.size(20.dp))
            else Text("Enviar correo de recuperación")
        }
    }
}