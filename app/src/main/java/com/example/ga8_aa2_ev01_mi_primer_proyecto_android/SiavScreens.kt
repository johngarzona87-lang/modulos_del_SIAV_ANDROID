package com.example.ga8_aa2_ev01_mi_primer_proyecto_android

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. ESTRUCTURAS DE DATOS (Entidades del SIAV)
data class ProductoSIAV(
    val codigo: String,
    val nombre: String,
    val descripcion: String,
    val stockActual: Int,
    val estado: String
)

data class UsuarioSIAV(
    val id: String,
    val nombre: String,
    val correo: String,
    val rol: String
)

// 2. MÓDULO DE PRODUCTOS
@Composable
fun InventarioProductosScreen() {
    val listaProductos = listOf(
        ProductoSIAV("1", "Monitor Asus Tuf 27\"", "Monitor curvo FHD tasa de refresco 165Hz", 7, "OK"),
        ProductoSIAV("2", "Mouse Logitech G305", "Mouse inalámbrico para gaming sensor HERO", 25, "OK"),
        ProductoSIAV("3", "SSD Kingston NV2 1TB", "Unidad de estado sólido PCIe 4.0 NVMe", 14, "OK"),
        ProductoSIAV("4", "Memoria RAM Corsair 16GB", "Memoria DDR4 a 3200MHz con disipador", 2, "STOCK_BAJO"),
        ProductoSIAV("5", "Procesador AMD Ryzen 5 5600X", "6 núcleos y 12 hilos, frecuencia reloj de 3.7GHz", 6, "OK")
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Inventario de Productos", fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D6EFD)),
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        ) {
            Text("+ Nuevo Producto", color = Color.White, fontWeight = FontWeight.Bold)
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(listaProductos) { producto ->
                Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Código: ${producto.codigo}", fontWeight = FontWeight.SemiBold, color = Color.Gray)
                            Text(
                                text = producto.estado,
                                color = if (producto.estado == "STOCK_BAJO") Color(0xFFDC3545) else Color(0xFF198754),
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(producto.nombre, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(producto.descripcion, fontSize = 13.sp, color = Color.DarkGray)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Stock Actual: ${producto.stockActual}", fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

// 3. MÓDULO DE USUARIOS
@Composable
fun GestionUsuariosScreen() {
    val listaUsuarios = listOf(
        UsuarioSIAV("#1", "John Garzon", "jgarzon@siav.com", "ADMINISTRADOR"),
        UsuarioSIAV("#3", "Adriana Duran", "adriana.empleado@correo.com", "EMPLEADO"),
        UsuarioSIAV("#4", "Daniel Arevalo", "Darevalo@correo.com", "EMPLEADO"),
        UsuarioSIAV("#5", "Mariana Frezar", "Mafrezar@correo.com", "EMPLEADO"),
        UsuarioSIAV("#7", "Pedro Arevalo", "pedro.test@prueba.com", "VENDEDOR")
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Gestión de Usuarios", fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D6EFD)),
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        ) {
            Text("+ Registrar Usuario", color = Color.White, fontWeight = FontWeight.Bold)
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(listaUsuarios) { usuario ->
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA))) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(usuario.id, fontWeight = FontWeight.Bold, color = Color.Gray)
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = when(usuario.rol) {
                                        "ADMINISTRADOR" -> Color(0xFFCFE2FF)
                                        "EMPLEADO" -> Color(0xFFD1E7DD)
                                        else -> Color(0xFFFFF3CD)
                                    }
                                )
                            ) {
                                Text(usuario.rol, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), color = Color.Black)
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(usuario.nombre, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text(usuario.correo, fontSize = 13.sp, color = Color.DarkGray)
                    }
                }
            }
        }
    }
}