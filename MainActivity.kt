package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapp.ui.theme.MyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppTheme {
                MiAplicacion()
            }
        }
    }
}

@Composable
fun MiAplicacion() {

    var contador by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Curso de Android",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "¡ITMA II paps!",
                color = Color.Blue
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Esta es una descripción de lo que estamos aprendiendo hoy.")

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Presionaste el botón: $contador veces",
            style = MaterialTheme.typography.bodyLarge,
            color = Color(0xFF1565C0)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = when {
                contador == 0 -> "¡Presiona para empezar!"
                contador < 5  -> "¡Buen inicio!"
                contador < 10 -> "¡Ya eres un experto!"
                else          -> "¡Imparable!"
            },
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { contador++ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Empezar ahora")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { contador = 0 },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Reiniciar")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPrevia() {
    MyAppTheme {
        MiAplicacion()
    }
}