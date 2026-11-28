package com.utl.conciertos

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.utl.conciertos.presentation.concerts.ConcertDetailScreen
import com.utl.conciertos.presentation.concerts.ConcertFormScreen
import com.utl.conciertos.presentation.concerts.ConcertListScreen
import com.utl.conciertos.presentation.home.HomeScreen
import com.utl.conciertos.ui.theme.ConciertosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConciertosTheme {
                ConciertosNavigation()
            }
        }
    }
}

@Composable
private fun ConciertosNavigation() {
    val navController = rememberNavController()

    // La API es pública; la aplicación entra directamente al catálogo.
    NavHost(navController = navController, startDestination = "home/Invitado") {
        composable(
            route = "home/{userName}",
            arguments = listOf(navArgument("userName") { type = NavType.StringType })
        ) { entry ->
            HomeScreen(
                userName = Uri.decode(entry.arguments?.getString("userName").orEmpty()),
                onConcerts = { navController.navigate("concerts") },
                onCreate = { navController.navigate("form") }
            )
        }
        composable("concerts") {
            ConcertListScreen(
                onBack = { navController.popBackStack() },
                onDetail = { id -> navController.navigate("detail/${Uri.encode(id)}") },
                onCreate = { navController.navigate("form") }
            )
        }
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { entry ->
            ConcertDetailScreen(
                id = Uri.decode(entry.arguments?.getString("id").orEmpty()),
                onBack = { navController.popBackStack() },
                onEdit = { id -> navController.navigate("form?id=${Uri.encode(id)}") },
                onDeleted = { navController.popBackStack() }
            )
        }
        composable(
            route = "form?id={id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) { entry ->
            ConcertFormScreen(
                id = entry.arguments?.getString("id")?.let(Uri::decode),
                onBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() }
            )
        }
    }
}
