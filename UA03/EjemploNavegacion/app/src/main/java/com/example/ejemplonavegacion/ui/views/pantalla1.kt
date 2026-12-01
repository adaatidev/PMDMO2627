package com.example.ejemplonavegacion.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.AlignmentLine
import androidx.navigation.NavController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun VistaLista(navController: NavController, modifier: Modifier = Modifier) {
    var texto by remember { mutableStateOf("") }
    //  Implementación de la vista de la lista
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Texto 1")
        OutlinedTextField(
            modifier = Modifier,
            onValueChange = { texto = it },
            value = texto,
            label = { Text(text = "Escribe tu texto") }
        )
        Button(onClick = { navController.navigate("detalle/$texto") }) {
            Text(text = "Ir a detalle")
        }
    }
}