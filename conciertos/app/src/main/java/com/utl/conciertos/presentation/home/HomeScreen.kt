package com.utl.conciertos.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.utl.conciertos.presentation.common.ConcertBottomBar

@Composable
fun HomeScreen(
    userName: String,
    onConcerts: () -> Unit,
    onCreate: () -> Unit,
    onProfile: () -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        bottomBar = {
            ConcertBottomBar(
                selected = "home",
                onHome = {},
                onConcerts = onConcerts,
                onCreate = onCreate,
                onProfile = onProfile
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text("Hola, $userName", style = MaterialTheme.typography.headlineMedium)
            Text("Tu próxima experiencia musical está aquí", color = MaterialTheme.colorScheme.secondary)

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Column(
                    modifier = Modifier.background(
                        Brush.linearGradient(listOf(Color(0xFF312E81), Color(0xFF7C3AED), Color(0xFFEC4899)))
                    ).padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("♫", color = Color.White, fontSize = 42.sp)
                    Text("Siente el ritmo", style = MaterialTheme.typography.headlineSmall, color = Color.White)
                    Text("Explora artistas, fechas y lugares para encontrar tu próximo concierto.", color = Color(0xFFF3E8FF))
                    Button(onClick = onConcerts) { Text("Explorar conciertos") }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                Button(onClick = onCreate, modifier = Modifier.weight(1f)) { Text("＋ Registrar") }
                OutlinedButton(onClick = onLogout, modifier = Modifier.weight(1f)) { Text("Salir") }
            }
        }
    }
}

@Composable
fun ProfileScreen(
    userName: String,
    onHome: () -> Unit,
    onConcerts: () -> Unit,
    onCreate: () -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        bottomBar = {
            ConcertBottomBar(
                selected = "profile",
                onHome = onHome,
                onConcerts = onConcerts,
                onCreate = onCreate,
                onProfile = {}
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Perfil", style = MaterialTheme.typography.headlineMedium)
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
                Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("●", color = MaterialTheme.colorScheme.primary, fontSize = 42.sp)
                    Text(userName, style = MaterialTheme.typography.titleLarge)
                    Text("Cuenta activa", color = MaterialTheme.colorScheme.secondary)
                }
            }
            OutlinedButton(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
                Text("Cerrar sesión")
            }
        }
    }
}
