package com.utl.conciertos.presentation.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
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

    Box(
        modifier = Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF100B2E), Color(0xFF7C3AED), Color(0xFFEC4899)))
        ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(22.dp)) {
            Text("♫", color = Color.White, fontSize = 58.sp)
            Text("CONCIERTOS", style = MaterialTheme.typography.displaySmall, color = Color.White)
            Text("Vive la música en directo", color = Color(0xFFE9D5FF))
            Spacer(Modifier.height(26.dp))
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Bienvenido", style = MaterialTheme.typography.headlineSmall, color = Color(0xFF211A47))
                    AppTextField(email, { email = it }, "Correo electrónico", placeholder = "tu@correo.com")
                    AppTextField(password, { password = it }, "Contraseña", visualTransformation = PasswordVisualTransformation())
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
                    OutlinedButton(onClick = onRegister, modifier = Modifier.fillMaxWidth()) {
                        Text("Crear una cuenta")
                    }
                }
            }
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

    Box(
        modifier = Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF100B2E), Color(0xFF312E81), Color(0xFF0891B2)))
        ),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.padding(22.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Crear cuenta", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF211A47))
                Text("Únete a la comunidad musical", style = MaterialTheme.typography.bodyMedium)
                AppTextField(name, { name = it }, "Nombre completo")
                AppTextField(email, { email = it }, "Correo electrónico")
                AppTextField(password, { password = it }, "Contraseña", visualTransformation = PasswordVisualTransformation())
                AppTextField(confirmation, { confirmation = it }, "Confirmar contraseña", visualTransformation = PasswordVisualTransformation())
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
                OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Volver al acceso") }
            }
        }
    }
}
