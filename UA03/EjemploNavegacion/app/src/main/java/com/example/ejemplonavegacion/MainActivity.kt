package com.example.ejemplonavegacion

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ejemplonavegacion.ui.theme.EjemploNavegacionTheme
import com.example.ejemplonavegacion.ui.views.VistaDetalle
import com.example.ejemplonavegacion.ui.views.VistaLista
import com.example.ejemplonavegacion.ui.views.VistaOtra

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            EjemploNavegacionTheme {
                val modifier: Modifier = Modifier.fillMaxSize()
                Scaffold(modifier = modifier) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "lista"
                    ) {
                        composable("lista") {
                            VistaLista(navController, modifier = modifier.padding(innerPadding))
                        }
                        composable("detalle/{texto}") { backStackEntry ->
                            val texto = backStackEntry.arguments?.getString("texto")
                            if (texto == null) {
                                Toast.makeText(
                                    this@MainActivity,
                                    "No se recibió texto",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                VistaDetalle(
                                    navController,
                                    modifier = modifier.padding(innerPadding),
                                    textoEnviado = texto
                                )
                            }
                        }
                        composable("otro") {
                            VistaOtra(
                                navController = navController,
                                modifier = modifier.padding(innerPadding)
                            )
                        }
                    }
                }
            }
        }
    }
}