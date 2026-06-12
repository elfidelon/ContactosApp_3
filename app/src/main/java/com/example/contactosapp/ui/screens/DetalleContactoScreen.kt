package com.example.contactosapp.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

/**
 * Pantalla de detalle de un contacto seleccionado.
 *
 * Funcionalidades:
 * - Muestra avatar, nombre, teléfono y dirección.
 * - Botón "Abrir marcador"     → Intent ACTION_DIAL   (sin permiso).
 * - Botón "Llamar directo"     → Intent ACTION_CALL   (requiere CALL_PHONE).
 * - Botón "Compartir contacto" → Intent ACTION_SEND   (sin permiso, chooser).
 * - IconButton junto a dirección → Intent ACTION_VIEW con URI geo: (abre Maps).
 * - Botón de retroceso         → popBackStack().
 *
 * @param nombre    Nombre del contacto (ya decodificado de la URL).
 * @param telefono  Teléfono del contacto (ya decodificado de la URL).
 * @param fotoRes   ID de recurso del avatar.
 * @param direccion Dirección física del contacto (ya decodificada de la URL).
 * @param onBack    Lambda para regresar a la pantalla anterior.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleContactoScreen(
    nombre: String,
    telefono: String,
    fotoRes: Int,
    direccion: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    // ── Launcher para solicitar el permiso CALL_PHONE ────────────────────────
    // Se registra aquí (nivel Composable) para poder lanzarlo desde los botones.
    val permisoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) {
            ejecutarLlamadaDirecta(context, telefono)
        } else {
            Toast.makeText(
                context,
                "Se necesita el permiso de llamada para usar esta función.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de contacto") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Spacer(modifier = Modifier.height(8.dp))

            // ── Avatar grande ────────────────────────────────────────────────
            AvatarCircular(
                fotoRes = fotoRes,
                nombre = nombre,
                size = 120
            )

            // ── Nombre del contacto ──────────────────────────────────────────
            Text(
                text = nombre,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground
            )

            // ── Card con teléfono y dirección ────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // ── Fila: Teléfono ───────────────────────────────────────
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Teléfono",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = telefono,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                    // ── Fila: Dirección + botón Google Maps ──────────────────
                    // El IconButton de Maps se muestra alineado a la derecha
                    // junto al texto de la dirección para acceso rápido.
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        // Icono de ubicación + texto de dirección
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Icono rojo de ubicación (pin de Maps)
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = Color(0xFFE53935), // rojo Material clásico de Maps
                                modifier = Modifier
                                    .size(22.dp)
                                    .padding(top = 2.dp)
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Dirección",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = direccion,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // ── IconButton: Abrir Google Maps ────────────────────
                        // Lanza un Intent ACTION_VIEW con URI "geo:0,0?q=<dirección>"
                        // No requiere permisos. Si Maps no está instalado, muestra Toast.
                        IconButton(
                            onClick = {
                                abrirEnGoogleMaps(context, direccion)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Map,
                                contentDescription = "Abrir en Google Maps",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // ── Botón: Abrir marcador (ACTION_DIAL) ──────────────────────────
            // No requiere ningún permiso del usuario.
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:$telefono")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Abrir marcador",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // ── Botón: Llamar directo (ACTION_CALL) ──────────────────────────
            // Requiere el permiso CALL_PHONE. Si no está concedido, lo solicita.
            Button(
                onClick = {
                    val permisoActual = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.CALL_PHONE
                    )
                    if (permisoActual == PackageManager.PERMISSION_GRANTED) {
                        ejecutarLlamadaDirecta(context, telefono)
                    } else {
                        permisoLauncher.launch(Manifest.permission.CALL_PHONE)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Call,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Llamar directo",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // ── Botón: Compartir contacto (ACTION_SEND) ──────────────────────
            // Abre el chooser del sistema para compartir texto plano.
            // No requiere ningún permiso del usuario.
            Button(
                onClick = {
                    compartirContacto(context, nombre, telefono)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Compartir contacto",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // ── Botón: Regresar ──────────────────────────────────────────────
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Regresar",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

// ════════════════════════════════════════════════════════════════════════════
// Funciones privadas de Intent
// ════════════════════════════════════════════════════════════════════════════

/**
 * Lanza Intent ACTION_CALL para realizar una llamada directa.
 * Solo invocar si el permiso CALL_PHONE ya está concedido.
 */
private fun ejecutarLlamadaDirecta(context: android.content.Context, telefono: String) {
    val intent = Intent(Intent.ACTION_CALL).apply {
        data = Uri.parse("tel:$telefono")
    }
    context.startActivity(intent)
}

/**
 * Lanza Intent ACTION_SEND para compartir nombre y teléfono como texto plano.
 * Muestra el chooser del sistema para que el usuario elija la app destino.
 * No requiere permisos.
 */
private fun compartirContacto(
    context: android.content.Context,
    nombre: String,
    telefono: String
) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, "Nombre: $nombre\nTeléfono: $telefono")
        putExtra(Intent.EXTRA_SUBJECT, "Información de contacto")
    }
    context.startActivity(Intent.createChooser(intent, "Compartir contacto vía"))
}

/**
 * Abre Google Maps con la dirección del contacto usando un URI geo:.
 *
 * El URI "geo:0,0?q=<dirección_codificada>" le indica a Maps que busque
 * la dirección textual en lugar de coordenadas exactas. Se usa Uri.encode()
 * para escapar espacios, comas y otros caracteres especiales.
 *
 * Flujo:
 * 1. Construir URI geo con la dirección codificada.
 * 2. Crear Intent ACTION_VIEW apuntando a ese URI.
 * 3. Restringir el Intent a com.google.android.apps.maps con setPackage().
 * 4. Verificar con resolveActivity() si Maps está instalado.
 * 5. Si está → startActivity(); si no → mostrar Toast informativo.
 *
 * No requiere permisos. Requiere <queries> en el Manifest (API 30+).
 *
 * @param context   Contexto de la Activity/Composable.
 * @param direccion Dirección textual a buscar en Maps.
 */
private fun abrirEnGoogleMaps(context: android.content.Context, direccion: String) {
    // 1. URI geo: con la dirección codificada para evitar caracteres inválidos en URL
    val uri = Uri.parse("geo:0,0?q=${Uri.encode(direccion)}")

    // 2. Intent implícito ACTION_VIEW dirigido al URI geo
    val intent = Intent(Intent.ACTION_VIEW, uri).apply {
        // 3. Restringir a Google Maps para evitar que otro app intercepte el Intent
        setPackage("com.google.android.apps.maps")
    }

    // 4. Verificar que Google Maps está instalado antes de lanzar
    @Suppress("DEPRECATION") // resolveActivity es la API correcta para este patrón
    if (intent.resolveActivity(context.packageManager) != null) {
        context.startActivity(intent)
    } else {
        // 5. Informar al usuario si Maps no está disponible en el dispositivo
        Toast.makeText(
            context,
            "No se encontró una aplicación de mapas",
            Toast.LENGTH_SHORT
        ).show()
    }
}
