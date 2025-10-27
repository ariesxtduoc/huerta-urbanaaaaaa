package com.example.huertaurbana.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.huertaurbana.ui.theme.HuertaurbanaTheme // Asegúrate de tener este import

// Simulamos un modelo de datos simple para la UI (idealmente vendría de data/model)
data class ProductoUi(val nombre: String, val precio: String, val codigo: String)

// Datos de ejemplo basados en el caso HuertoHogar
val productosDeEjemplo = listOf(
    ProductoUi("Manzanas Fuji", "1,200 CLP/kg", "FR001"),
    ProductoUi("Naranjas Valencia", "1,000 CLP/kg", "FR002"),
    ProductoUi("Zanahorias Orgánicas", "900 CLP/kg", "VR001"),
    ProductoUi("Espinacas Frescas", "700 CLP/500g", "VR002")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    // Aquí se pasarían los ViewModels y las acciones de navegación
    onProductClick: (String) -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("HuertoHogar 🏡") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                ),
                actions = {
                    IconButton(onClick = { /* Navegar a Carrito */ }) {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = "Carrito de compras")
                    }
                }
            )
        }
    ) { innerPadding ->
        Catalogo(
            productos = productosDeEjemplo,
            modifier = Modifier.padding(innerPadding),
            onProductClick = onProductClick
        )
    }
}

@Composable
fun Catalogo(
    productos: List<ProductoUi>,
    modifier: Modifier = Modifier,
    onProductClick: (String) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 80.dp)
    ) {
        item {
            // Título principal con la tipografía y color de HuertoHogar
            Text(
                text = "Productos Frescos del Campo al Hogar",
                style = MaterialTheme.typography.headlineLarge, // Usando Playfair Display
                color = MaterialTheme.colorScheme.tertiary, // Usando el Marrón Claro
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        // Usamos items(productos) para iterar sobre la lista
        items(productos) { producto ->
            ProductListItem(producto = producto, onClick = { onProductClick(producto.codigo) })
        }

        item {
            Spacer(modifier = Modifier.height(32.dp))
            // Botón de promoción usando el color de acento secundario
            Button(
                onClick = { /* Ver Ofertas */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary, // Amarillo Mostaza
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text("¡Ver Ofertas Especiales! ✨")
            }
        }
    }
}

@Composable
fun ProductListItem(producto: ProductoUi, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Columna para nombre y código
            Column {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Código: ${producto.codigo}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            // Precio con el color primario de acento
            Text(
                text = producto.precio,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary // Verde Esmeralda
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HuertaurbanaTheme {
        HomeScreen()
    }
}