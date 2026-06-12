package com.example.contactosapp.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.contactosapp.ui.screens.DetalleContactoScreen
import com.example.contactosapp.ui.screens.ListaContactosScreen

/**
 * Rutas de navegación definidas como constantes para evitar errores tipográficos.
 */
object Rutas {
    const val LISTA = "lista"

    // La ruta incluye {direccion} como nuevo segmento codificado en URL
    const val DETALLE = "detalle/{nombre}/{telefono}/{fotoRes}/{direccion}"

    /**
     * Construye la ruta de detalle codificando TODOS los parámetros de tipo String
     * con Uri.encode() para evitar roturas por caracteres especiales:
     * espacios → %20, comas → %2C, / → %2F, + → %2B, etc.
     */
    fun detalleRuta(
        nombre: String,
        telefono: String,
        fotoRes: Int,
        direccion: String
    ): String {
        val nombreEnc    = Uri.encode(nombre)
        val telefonoEnc  = Uri.encode(telefono)
        val direccionEnc = Uri.encode(direccion)
        return "detalle/$nombreEnc/$telefonoEnc/$fotoRes/$direccionEnc"
    }
}

/**
 * Composable raíz de navegación.
 * Configura el NavHost con todas las rutas de la aplicación.
 */
@Composable
fun AppNavigation() {
    // Controlador de navegación: mantiene el estado del back stack
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.LISTA
    ) {

        // ── Pantalla 1: Lista de contactos ──────────────────────────────────
        composable(route = Rutas.LISTA) {
            ListaContactosScreen(
                onContactoClick = { nombre, telefono, fotoRes, direccion ->
                    navController.navigate(
                        Rutas.detalleRuta(nombre, telefono, fotoRes, direccion)
                    )
                }
            )
        }

        // ── Pantalla 2: Detalle del contacto ────────────────────────────────
        composable(
            route = Rutas.DETALLE,
            arguments = listOf(
                navArgument("nombre") {
                    type = NavType.StringType
                    // Navigation decodifica %XX automáticamente al extraer el argumento
                },
                navArgument("telefono") {
                    type = NavType.StringType
                },
                navArgument("fotoRes") {
                    type = NavType.IntType
                },
                navArgument("direccion") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            // Extraemos y decodificamos explícitamente para mayor claridad y seguridad
            val nombre    = Uri.decode(backStackEntry.arguments?.getString("nombre")    ?: "")
            val telefono  = Uri.decode(backStackEntry.arguments?.getString("telefono")  ?: "")
            val fotoRes   = backStackEntry.arguments?.getInt("fotoRes") ?: 0
            val direccion = Uri.decode(backStackEntry.arguments?.getString("direccion") ?: "")

            DetalleContactoScreen(
                nombre    = nombre,
                telefono  = telefono,
                fotoRes   = fotoRes,
                direccion = direccion,
                onBack    = { navController.popBackStack() }
            )
        }
    }
}
