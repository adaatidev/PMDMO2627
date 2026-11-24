package com.example.ua03_b2jpc.bloque1

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ua03_b2jpc.R

@Composable
fun TarjetaDeProducto() {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ){
        Column(
            modifier = Modifier
                .padding(16.dp)
        ){
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = "Imagen producto",
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .padding(16.dp),
                Arrangement.SpaceBetween,
                Alignment.CenterVertically
            ){
                Text(
                    text = "Producto",
                    style = MaterialTheme.typography.titleLarge
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun TarjetaDeProductoPreview() {
    TarjetaDeProducto()
}