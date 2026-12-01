package com.example.ua03_b3jpc.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun VistaInicio(navController: NavController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Listado de ejercicios")
        Button(onClick = { navController.navigate("homescreen") }) {
            Text(text = "Ejercicio 1")
        }
        Button(onClick = { navController.navigate("") }) {
            Text(text = "Ejercicio 2")
        }
        Button(onClick = { navController.navigate("") }) {
            Text(text = "Ejercicio 3")
        }
        Button(onClick = { navController.navigate("") }) {
            Text(text = "Ejercicio 4")
        }
    }
}