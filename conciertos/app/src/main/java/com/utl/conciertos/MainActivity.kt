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
import com.utl.conciertos.presentation.auth.LoginScreen
import com.utl.conciertos.presentation.auth.RegisterScreen
import com.utl.conciertos.presentation.concerts.ConcertDetailScreen
import com.utl.conciertos.presentation.concerts.ConcertFormScreen
import com.utl.conciertos.presentation.concerts.ConcertListScreen
import com.utl.conciertos.presentation.home.HomeScreen
import com.utl.conciertos.presentation.home.ProfileScreen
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

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onRegister = { navController.navigate("register") },
                onSuccess = { name ->
                    navController.navigate("home/${Uri.encode(name)}") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("register") {
            RegisterScreen(
                onBack = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() }
            )
        }
        composable(
            route = "home/{userName}",
            arguments = listOf(navArgument("userName") { type = NavType.StringType })
        ) { entry ->
            val userName = Uri.decode(entry.arguments?.getString("userName").orEmpty())
            HomeScreen(
                userName = userName,
                onConcerts = { navController.navigate("concerts/${Uri.encode(userName)}") },
                onCreate = { navController.navigate("form") },
                onProfile = { navController.navigate("profile/${Uri.encode(userName)}") },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable(
            route = "concerts/{userName}",
            arguments = listOf(navArgument("userName") { type = NavType.StringType })
        ) { entry ->
            ConcertListScreen(
                userName = Uri.decode(entry.arguments?.getString("userName").orEmpty()),
                onBack = { navController.popBackStack() },
                onHome = { navController.navigate("home/${entry.arguments?.getString("userName")}") },
                onProfile = { navController.navigate("profile/${entry.arguments?.getString("userName")}") },
                onDetail = { id -> navController.navigate("detail/${Uri.encode(id)}") },
                onCreate = { navController.navigate("form") }
            )
        }
        composable(
            route = "profile/{userName}",
            arguments = listOf(navArgument("userName") { type = NavType.StringType })
        ) { entry ->
            val userName = Uri.decode(entry.arguments?.getString("userName").orEmpty())
            ProfileScreen(
                userName = userName,
                onHome = { navController.navigate("home/${Uri.encode(userName)}") },
                onConcerts = { navController.navigate("concerts/${Uri.encode(userName)}") },
                onCreate = { navController.navigate("form") },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                }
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
