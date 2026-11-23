package com.example.ua03_b1jpc

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ua03_b1jpc.R

// EJERCICIO 15 + 16: Modelo de datos del desarrollador
data class DevProfile(
    val id: Int,
    val name: String,
    val role: String,
    val avatarUrl: String // Añadido en el Ejercicio 16
)

// EJERCICIOS 15 y 17: Pantalla de directorio con buscador y lista eficiente
@Composable
fun DevDirectoryScreen() {
    // Lista simulada de 10 desarrolladores con avatares reales de prueba
    val devList = remember {
        listOf(
            DevProfile(1, "Carlos Pérez", "Android Developer", "https://i.pravatar.cc/150?img=1"),
            DevProfile(2, "Laura Gómez", "Frontend React", "https://i.pravatar.cc/150?img=2"),
            DevProfile(3, "Miguel Ángel", "Backend Kotlin", "https://i.pravatar.cc/150?img=3"),
            DevProfile(4, "Sofía Ruiz", "Fullstack", "https://i.pravatar.cc/150?img=4"),
            DevProfile(5, "Javier López", "iOS Developer", "https://i.pravatar.cc/150?img=5"),
            DevProfile(6, "Elena Navarro", "UI/UX Designer", "https://i.pravatar.cc/150?img=6"),
            DevProfile(7, "David Torres", "DevOps Engineer", "https://i.pravatar.cc/150?img=7"),
            DevProfile(8, "Lucía Martín", "Mobile Lead", "https://i.pravatar.cc/150?img=8"),
            DevProfile(9, "Pablo Sánchez", "Backend Java", "https://i.pravatar.cc/150?img=9"),
            DevProfile(10, "Marta Díaz", "Data Engineer", "https://i.pravatar.cc/150?img=10")
        )
    }

    // EJERCICIO 17: Estado del texto del buscador
    var searchQuery by remember { mutableStateOf("") }

    // Lista filtrada automáticamente según lo que se escriba en searchQuery
    val filteredList = devList.filter { profile ->
        profile.name.contains(searchQuery, ignoreCase = true) ||
                profile.role.contains(searchQuery, ignoreCase = true)
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Barra de búsqueda (Ejercicio 17)
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Buscar por nombre o rol...") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Lista con scroll eficiente (solo dibuja en pantalla lo que se ve)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(
                items = filteredList,
                key = { it.id } // La clave única ayuda a mantener los likes al filtrar o hacer scroll
            ) { profile ->
                DevProfileCard(profile = profile)
            }
        }
    }
}

// Tarjeta individual de cada perfil (Ejercicios 15, 16 y 18)
@Composable
fun DevProfileCard(profile: DevProfile) {
    // EJERCICIO 18: Estados individuales de "Me gusta" por cada tarjeta
    var isLiked by rememberSaveable { mutableStateOf(false) }
    var likesCount by rememberSaveable { mutableIntStateOf(12) } // Empezamos con 12 likes simulados

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // EJERCICIO 16: Carga de imagen desde internet usando Coil
            AsyncImage(
                model = profile.avatarUrl,
                contentDescription = "Avatar de ${profile.name}",
                placeholder = painterResource(R.drawable.ic_launcher_foreground), // Mientras carga
                error = painterResource(R.drawable.ic_launcher_foreground), // Si falla internet
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
            )

            // Datos del desarrollador (weight(1f) empuja el botón de like al extremo derecho)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp)
            ) {
                Text(text = profile.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = profile.role, color = Color.Gray, fontSize = 14.sp)
            }

            // EJERCICIO 18: Botón de corazón y contador
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = {
                    isLiked = !isLiked // Invierte true <-> false
                    if (isLiked) likesCount++ else likesCount-- // Suma o resta 1
                }) {
                    Icon(
                        imageVector = if (isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Me gusta",
                        tint = if (isLiked) Color.Red else Color.Gray
                    )
                }
                Text(text = likesCount.toString())
            }
        }
    }
}