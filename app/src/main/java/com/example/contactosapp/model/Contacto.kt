package com.example.contactosapp.model

/**
 * Modelo de datos que representa un contacto.
 *
 * @param nombre    Nombre completo del contacto.
 * @param telefono  Número de teléfono con formato internacional.
 * @param fotoRes   ID de recurso drawable para el avatar del contacto.
 * @param direccion Dirección física del contacto (calle, colonia, ciudad).
 */
data class Contacto(
    val nombre: String,
    val telefono: String,
    val fotoRes: Int,
    val direccion: String
)
