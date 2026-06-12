package com.example.contactosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.contactosapp.navigation.AppNavigation
import com.example.contactosapp.ui.theme.ContactosAppTheme

/**
 * Punto de entrada de la aplicación.
 * Configura el tema y delega toda la navegación a AppNavigation.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Habilita diseño edge-to-edge (pantalla completa con insets)
        enableEdgeToEdge()
        setContent {
            ContactosAppTheme {
                // AppNavigation gestiona el NavHost y todas las rutas
                AppNavigation()
            }
        }
    }
}
