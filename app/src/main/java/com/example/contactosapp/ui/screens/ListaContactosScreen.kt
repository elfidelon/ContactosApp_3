package com.example.contactosapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.contactosapp.R
import com.example.contactosapp.data.ContactosRepository
import com.example.contactosapp.model.Contacto

/**
 * Pantalla principal que muestra la lista de contactos.
 *
 * @param onContactoClick Callback que recibe nombre, teléfono, fotoRes y dirección
 *        para navegar a la pantalla de detalle.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaContactosScreen(
    onContactoClick: (nombre: String, telefono: String, fotoRes: Int, direccion: String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Mis Contactos",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->

        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 12.dp,
                bottom = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(
                items = ContactosRepository.contactos,
                key = { contacto -> contacto.telefono } // clave estable para recomposición eficiente
            ) { contacto ->
                ContactoCard(
                    contacto = contacto,
                    onClick = {
                        onContactoClick(
                            contacto.nombre,
                            contacto.telefono,
                            contacto.fotoRes,
                            contacto.direccion
                        )
                    }
                )
            }
        }
    }
}

/**
 * Card individual para cada contacto de la lista.
 * Muestra avatar circular, nombre y teléfono.
 */
@Composable
private fun ContactoCard(
    contacto: Contacto,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // ── Avatar circular ──────────────────────────────────────────────
            AvatarCircular(fotoRes = contacto.fotoRes, nombre = contacto.nombre)

            // ── Información del contacto ─────────────────────────────────────
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = contacto.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = contacto.telefono,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )
            }
        }
    }
}

/**
 * Avatar circular reutilizable.
 * Muestra las iniciales del nombre sobre un fondo de color primario.
 */
@Composable
fun AvatarCircular(
    fotoRes: Int,
    nombre: String,
    size: Int = 52
) {
    val sizeDp = size.dp

    if (fotoRes != 0 && fotoRes != R.drawable.ic_avatar_placeholder) {
        Box(
            modifier = Modifier
                .size(sizeDp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = obtenerIniciales(nombre),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    } else {
        Box(
            modifier = Modifier
                .size(sizeDp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Avatar de $nombre",
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size((size * 0.6f).dp)
            )
        }
    }
}

/**
 * Extrae las iniciales de un nombre completo.
 * Ejemplo: "Ana García" → "AG"
 */
private fun obtenerIniciales(nombre: String): String {
    return nombre
        .trim()
        .split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercaseChar().toString() }
}
