package com.utl.conciertos.presentation.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.utl.conciertos.presentation.common.AppTextField
import com.utl.conciertos.presentation.common.ErrorContent
import com.utl.conciertos.presentation.common.LoadingContent
import com.utl.conciertos.presentation.common.UiState

@Composable
fun LoginScreen(
    onRegister: () -> Unit,
    onSuccess: (String) -> Unit,
    authViewModel: AuthViewModel = viewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val state = authViewModel.state

    LaunchedEffect(state) {
        if (state is UiState.Success) onSuccess(state.data.nombre)
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("CONCERTOS", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary)
        Text("Descubre tu próximo concierto", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(32.dp))
        AppTextField(email, { email = it }, "Correo electrónico", placeholder = "tu@correo.com")
        Spacer(Modifier.height(12.dp))
        AppTextField(password, { password = it }, "Contraseña", visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(20.dp))

        when (state) {
            UiState.Loading -> LoadingContent()
            is UiState.Error -> ErrorContent(state.message)
            else -> Unit
        }

        Button(
            onClick = { authViewModel.iniciarSesion(email, password) },
            enabled = state !is UiState.Loading,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Iniciar sesión") }
        Spacer(Modifier.height(10.dp))
        OutlinedButton(onClick = onRegister, modifier = Modifier.fillMaxWidth()) {
            Text("Crear una cuenta")
        }
    }
}

@Composable
fun RegisterScreen(
    onBack: () -> Unit,
    onSuccess: () -> Unit,
    authViewModel: AuthViewModel = viewModel()
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmation by remember { mutableStateOf("") }
    val state = authViewModel.state

    LaunchedEffect(state) {
        if (state is UiState.Success) onSuccess()
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Crear cuenta", style = MaterialTheme.typography.headlineMedium)
        Text("Guarda tus conciertos favoritos", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(24.dp))
        AppTextField(name, { name = it }, "Nombre completo")
        Spacer(Modifier.height(10.dp))
        AppTextField(email, { email = it }, "Correo electrónico")
        Spacer(Modifier.height(10.dp))
        AppTextField(password, { password = it }, "Contraseña", visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(10.dp))
        AppTextField(confirmation, { confirmation = it }, "Confirmar contraseña", visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(16.dp))

        when (state) {
            UiState.Loading -> LoadingContent()
            is UiState.Error -> ErrorContent(state.message)
            else -> Unit
        }
        Button(
            onClick = { authViewModel.registrar(name, email, password, confirmation) },
            enabled = state !is UiState.Loading,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Registrarme") }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Volver al acceso") }
    }
}
