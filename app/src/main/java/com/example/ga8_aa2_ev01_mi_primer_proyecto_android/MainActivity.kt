package com.example.ga8_aa2_ev01_mi_primer_proyecto_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ga8_aa2_ev01_mi_primer_proyecto_android.ui.theme.GA8AA2EV01MIPRIMERPROYECTOANDROIDTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GA8AA2EV01MIPRIMERPROYECTOANDROIDTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        // Aquí llamamos al módulo de productos que ya existirá en SiavScreens
                        InventarioProductosScreen()
                    }
                }
            }
        }
    }
}

// ==========================================
// VISTAS PREVIAS PARA EL PANEL DE DISEÑO
// ==========================================

@Preview(showBackground = true, name = "Vista Previa - Inventario Productos")
@Composable
fun ProductosPreview() {
    GA8AA2EV01MIPRIMERPROYECTOANDROIDTheme {
        InventarioProductosScreen()
    }
}

@Preview(showBackground = true, name = "Vista Previa - Gestión Usuarios")
@Composable
fun UsuariosPreview() {
    GA8AA2EV01MIPRIMERPROYECTOANDROIDTheme {
        GestionUsuariosScreen()
    }
}