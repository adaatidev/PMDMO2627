package com.example.ua03_b1jpc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class SummaryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Recoge los datos enviados desde MainActivity a través del Intent
        val name = intent.getStringExtra("EXTRA_NAME") ?: "Sin nombre"
        val email = intent.getStringExtra("EXTRA_EMAIL") ?: "Sin email"
        val role = intent.getStringExtra("EXTRA_ROLE") ?: "Sin rol"
        val experience = intent.getFloatExtra("EXTRA_EXP", 0f)

        setContent {
            // Envolvemos en el tema del proyecto para mantener los mismos colores
            _root_ide_package_.com.example.ua03_b1jpc.ui.theme.UA03_B1JPCTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ProfileSummaryCard(
                        name = name,
                        email = email,
                        role = role,
                        experience = experience
                    )
                }
            }
        }
    }
}

// Ejercicio 12: Tarjeta Resumen de Perfil (Card y HorizontalDivider)
@Composable
fun ProfileSummaryCard(name: String, email: String, role: String, experience: Float) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Resumen del Perfil", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Text(text = "Nombre: $name")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Text(text = "Email: $email")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Text(text = "Rol: $role")
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Text(text = "Experiencia: ${String.format("%.1f", experience)} años")
        }
    }
}