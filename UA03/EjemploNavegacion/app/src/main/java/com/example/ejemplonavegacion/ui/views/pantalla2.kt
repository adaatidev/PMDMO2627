package com.example.ejemplonavegacion.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun VistaDetalle(
    navController: NavController,
    modifier: Modifier,
    textoEnviado: String
) {
    Column(
        modifier = modifier, verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = textoEnviado)
        Button(onClick = { navController.navigate("otro") }) {
            Text(text = "Siguiente")
        }
        Button(onClick = { navController.navigate("lista") }) {
            Text(text = "Atrás")
        }
    }
}