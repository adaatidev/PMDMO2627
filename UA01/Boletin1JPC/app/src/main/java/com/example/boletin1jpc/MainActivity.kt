package com.example.boletin1jpc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.boletin1jpc.ui.theme.Boletin1JPCTheme
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Boletin1JPCTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ProfileHeader(
                        texto = "Hola DevConnect",
                        resourceId = R.drawable.ic_launcher_foreground,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!", modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Boletin1JPCTheme {
        Greeting("Android")
    }
}


//  🚀 Bloque 1: Fundamentos y Diseño Visual Básico

//      Ejercicio 1: Hola DevConnect (Composable y Preview)
@Composable
fun HeaderBanner(title: String, modifier: Modifier = Modifier) {
    Text(
        modifier = modifier,
        text = title,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Blue
    )
}

@Preview(showBackground = true)
@Composable
fun HeaderBannerPreview() {
    Boletin1JPCTheme {
        HeaderBanner("Hola DevConnect")
    }
}


//      Ejercicio 2: Avatar del Desarrollador (Image y Modificadores)
@Composable
fun UserAvatar(resourceId: Int, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = resourceId),
        contentDescription = "Imagen",
        modifier = modifier
            .size(100.dp)
            .clip(CircleShape)
            .padding(8.dp)
    )
}


//      Ejercicio 3: Tarjeta de Encabezado de Perfil (Column y Row)
@Composable
fun ProfileHeader(texto: String, resourceId: Int, modifier: Modifier = Modifier) {
    Row (
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .border(2.dp,Color.DarkGray, CircleShape)
    ) {
        UserAvatar(resourceId = resourceId, modifier = modifier)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HeaderBanner(texto)
            Text("Kotlin development")
        }
    }
}


//  📝 Bloque 2: Formulario de Entrada de Datos
//      Ejercicio 4: Campo de Texto para Nombre de Usuario (TextField y State)
@Composable
fun UsernameInput() {
    var username by remember {
        mutableStateOf("")
    }
    OutlinedTextField(
        value = username,
        onValueChange = {
            username = it
        }
    )
    Text("Hola, $username")
}

//      Ejercicio 5: Formulario de Registro Estilizado (OutlinedTextField)
@Composable
fun RegisterForm() {
    var gmail by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    OutlinedTextField(
        value = gmail,
        onValueChange = {
            gmail = it
        }
    )

    OutlinedTextField(
        value = password,
        onValueChange = {
            password = it
        }
    )
}