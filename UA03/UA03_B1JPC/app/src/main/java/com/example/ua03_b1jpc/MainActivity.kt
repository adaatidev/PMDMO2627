package com.example.ua03_b1jpc

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ua03_b1jpc.ui.theme.UA03_B1JPCTheme
import com.example.ua03_b1jpc.SummaryActivity
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Estado que controla el modo claro/oscuro (Ejercicio 20)
            var isDarkMode by rememberSaveable { mutableStateOf(false) }

            // Usamos directamente el tema de tu proyecto pasándole isDarkMode
            UA03_B1JPCTheme(darkTheme = isDarkMode) {
                DevConnectApp(
                    isDarkMode = isDarkMode,
                    onToggleDarkMode = { isDarkMode = it }
                )
            }
        }
    }
}

// 🚀 Bloque 1: Fundamentos y Diseño Visual Básico
// Ejercicio 1: Hola DevConnect (Composable y Preview)
@Composable
fun HeaderBanner(title: String) {
    Text(
        text = title,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary // color principal del tema
    )
}

@Preview(showBackground = true)
@Composable
fun HeaderBannerPreview() {
    HeaderBanner(title = "Hola DevConnect")
}

// Ejercicio 2: Avatar del Desarrollador (Image y Modificadores)
@Composable
fun UserAvatar(resourceId: Int) {
    Image(
        painter = painterResource(id = resourceId),
        contentDescription = "Foto de perfil del desarrollador",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .padding(8.dp)
            .size(100.dp)
            .clip(CircleShape)
    )
}

// Ejercicio 3: Tarjeta de Encabezado de Perfil (Column y Row)
@Composable
fun ProfileHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        UserAvatar(resourceId = R.drawable.ic_launcher_foreground)

        Column(modifier = Modifier.padding(start = 8.dp)) {
            HeaderBanner(title = "Ada Atienza Devós")
            Text(
                text = "Desarrolladora de Android",
                style = MaterialTheme.typography.bodyMedium, // CORREGIDO: sin punto entre Material y Theme
                color = Color.Gray
            )
        }
    }
}

// 📝 Bloque 2: Formulario de Entrada de Datos
// Ejercicio 4: Campo de Texto para Nombre de Usuario (TextField y State)
@Composable
fun UsernameInput() {
    var username by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = username,
            onValueChange = { nuevoTexto -> username = nuevoTexto },
            label = { Text("Nombre del usuario") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(text = "Hola, $username")
    }
}

// Ejercicio 5: Formulario de Registro Estilizado (OutlinedTextField)
@Composable
fun RegisterForm() {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Icono Email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Icono Candado") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// Ejercicio 6: Selección de Rol Principal (RadioButton)
@Composable
fun RoleSelector() {
    val options = listOf("Frontend", "Backend", "Mobile", "Fullstack")
    var selectedRole by rememberSaveable { mutableStateOf(options[0]) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Selecciona tu rol principal:", fontWeight = FontWeight.Bold)

        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { selectedRole = option }
            ) {
                RadioButton(
                    selected = (option == selectedRole),
                    onClick = { selectedRole = option }
                )
                Text(text = option)
            }
        }
    }
}

// Ejercicio 7: Lista de Tecnologías de Interés (Checkbox)
@Composable
fun TechInterests() {
    var kotlinChecked by rememberSaveable { mutableStateOf(false) }
    var composeChecked by rememberSaveable { mutableStateOf(false) }
    var coroutinesChecked by rememberSaveable { mutableStateOf(false) }

    val totalSelected = listOf(kotlinChecked, composeChecked, coroutinesChecked).count { it }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Tecnologías de interés:", fontWeight = FontWeight.Bold)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = kotlinChecked, onCheckedChange = { kotlinChecked = it })
            Text("Kotlin")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = composeChecked, onCheckedChange = { composeChecked = it })
            Text("Jetpack Compose")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = coroutinesChecked, onCheckedChange = { coroutinesChecked = it })
            Text("Corrutinas")
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Total seleccionadas: $totalSelected", fontWeight = FontWeight.Medium)
    }
}

// ⚙️ Bloque 3: Controles Interactivos y Persistencia
// Ejercicio 8 y 10: Preferencias de Notificaciones (Switch)
@Composable
fun NotificationSettings() {
    var receiveNews by rememberSaveable { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = "Recibir novedades del sector")
        Switch(
            checked = receiveNews,
            onCheckedChange = { receiveNews = it }
        )
    }
}

// Ejercicio 9 y 10: Años de Experiencia (Slider)
@Composable
fun ExperienceSlider() {
    var experience by rememberSaveable { mutableFloatStateOf(0f) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Experiencia: ${String.format("%.1f", experience)} años")

        Slider(
            value = experience,
            onValueChange = { experience = it },
            valueRange = 0f..10f
        )
    }
}

// 🏛️ Bloque 4: Arquitectura Material Design y Diálogos
// Ejercicio 11: Botón de Registro y Feedback (Button y Toast)
@Composable
fun SubmitButton(
    name: String,
    email: String,
    role: String,
    experience: Float,
    onSaved: () -> Unit = {}
) {
    val context = LocalContext.current

    Button(
        onClick = {
            Toast.makeText(context, "Perfil guardado correctamente", Toast.LENGTH_SHORT).show()
            onSaved()

            val intent = Intent(context, SummaryActivity::class.java).apply {
                putExtra("EXTRA_NAME", name)
                putExtra("EXTRA_EMAIL", email)
                putExtra("EXTRA_ROLE", role)
                putExtra("EXTRA_EXP", experience)
            }
            context.startActivity(intent)
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = Color.White
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Guardar Perfil")
    }
}

// Ejercicios 13, 14, 19 y 20: Estructura Principal de la App
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DevConnectApp(isDarkMode: Boolean, onToggleDarkMode: (Boolean) -> Unit) {
    var username by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var selectedRole by rememberSaveable { mutableStateOf("Frontend") }
    var experience by rememberSaveable { mutableFloatStateOf(0f) }

    var showDialog by rememberSaveable { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("DevConnect") },
                actions = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = if (isDarkMode) "Oscuro" else "Claro", fontSize = 12.sp)
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = onToggleDarkMode,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Refresh, contentDescription = "Reiniciar formulario")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            ProfileHeader()

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Nombre") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Text("Experiencia: ${String.format("%.1f", experience)} años")
                Slider(value = experience, onValueChange = { experience = it }, valueRange = 0f..10f)
            }

            SubmitButton(
                name = username,
                email = email,
                role = selectedRole,
                experience = experience,
                onSaved = {
                    scope.launch {
                        snackbarHostState.showSnackbar("Perfil guardado correctamente")
                    }
                }
            )
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("¿Reiniciar formulario?") },
                text = { Text("Se perderán todos los datos introducidos.") },
                confirmButton = {
                    TextButton(onClick = {
                        username = ""
                        email = ""
                        selectedRole = "Frontend"
                        experience = 0f
                        showDialog = false
                    }) {
                        Text("Sí")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("No")
                    }
                }
            )
        }
    }
}