package com.example.huertaurbana.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// La clase principal se mantiene igual
class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Usamos tu tema de aplicación aquí si lo tienes definido,
            // por ahora usaré Surface para un fondo simple.
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background // Usa el color de fondo del tema
            ) {
                HuertaUrbanaApp()
            }
        }
    }
}

// --- Composable Principal con Estructura Básica (Scaffold) ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HuertaUrbanaApp() {
    // Scaffold proporciona la estructura principal (Barra superior, contenido, barra inferior, etc.)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Huerto Urbano 🌿") },
                actions = {
                    IconButton(onClick = { /* Acción para información */ }) {
                        Icon(Icons.Filled.Info, contentDescription = "Información")
                    }
                }
            )
        }
    ) { innerPadding ->
        // Llama al contenido principal de la pantalla
        ContenidoPrincipal(modifier = Modifier.padding(innerPadding))
    }
}

// --- Contenido de la Pantalla ---

@Composable
fun ContenidoPrincipal(modifier: Modifier = Modifier) {
    // LazyColumn es la mejor opción para manejar listas grandes y desplazables
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Spacer(modifier = Modifier.height(24.dp))
            // Un texto grande de bienvenida o mensaje principal
            Text(
                text = "¡Bienvenido a tu Espacio Verde!",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Simulación de los items de tu huerto
        item {
            Text(
                text = "Mis Plantas Actuales:",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )
        }

        // Items de ejemplo para la lista
        items(3) { index ->
            PlantaCard(nombre = "Tomate Cherry", dias = 25 + index * 5)
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { /* Acción para añadir nueva planta */ }) {
                Text("Añadir Nueva Planta 🌱")
            }
        }
    }
}

// --- Componente de Tarjeta para la Planta ---

@Composable
fun PlantaCard(nombre: String, dias: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = nombre,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Días: $dias",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

// --- Preview para ver el diseño ---

@Preview(showBackground = true)
@Composable
fun HuertaUrbanaPreview() {
    // Idealmente, se usaría tu tema aquí: Theme.Huertaurbana {}
    Surface {
        HuertaUrbanaApp()
    }
}
