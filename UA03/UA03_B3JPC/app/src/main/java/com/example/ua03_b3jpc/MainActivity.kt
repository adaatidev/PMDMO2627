package com.example.ua03_b3jpc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ua03_b3jpc.ui.theme.UA03_B3JPCTheme
import com.example.ua03_b3jpc.ui.views.HomeScreen
import com.example.ua03_b3jpc.ui.views.VistaInicio

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            UA03_B3JPCTheme {
                val modifier: Modifier = Modifier.fillMaxSize()
                Scaffold(modifier = modifier) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "inicio"
                    ) {
                        composable("inicio") {
                            VistaInicio(navController, modifier = modifier.padding(innerPadding))
                        }
                        composable("homescreen") {
                            HomeScreen(navController, modifier = modifier.padding(innerPadding))
                        }
                    }
                }
            }
        }
    }
}