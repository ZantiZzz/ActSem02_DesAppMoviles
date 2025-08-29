package com.example.actividad_semana02


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Transaccion(
    val titulo: String,
    val fecha: String,
    val monto: Double,
    val tipo: String // "gasto" o "ingreso"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TransaccionesVal()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransaccionesVal() {
    val transacciones = listOf(
        Transaccion("Metro", "28/08/23 07:30", 180.75, "gasto"),
        Transaccion("Pago de Internet", "27/08/23 10:00", 80.5, "gasto"),
        Transaccion("Prestamo", "26/08/23 13:45", 200.0, "ingreso"),
        Transaccion("Zapatillas Adidas", "28/08/23 07:30", 375.0, "gasto"),
        Transaccion("Pago de Luz", "27/08/23 10:00", 62.1, "gasto"),
        Transaccion("Venta de Audifonos", "26/08/23 13:45", 200.0, "ingreso"),
        Transaccion("Medileny's Chicken", "25/08/23 21:15", 95.0, "gasto"),
        Transaccion("Sueldo", "24/08/23 18:00", 1200.0, "ingreso")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Transacciones") }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            ListaTransacciones(transacciones)
        }
    }
}

@Composable
fun ListaTransacciones(transacciones: List<Transaccion>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        items(transacciones) { transaccion ->
            TransaccionCard(transaccion)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun TransaccionCard(transaccion: Transaccion) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = transaccion.titulo,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = transaccion.fecha,
                    color = Color.Gray,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            val colorMonto = if (transaccion.tipo == "gasto") Color.Red else Color.Blue

            Text(
                text = "S/ ${transaccion.monto}",
                color = colorMonto,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

