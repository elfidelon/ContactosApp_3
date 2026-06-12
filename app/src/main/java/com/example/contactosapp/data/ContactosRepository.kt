package com.example.contactosapp.data

import com.example.contactosapp.R
import com.example.contactosapp.model.Contacto

object ContactosRepository {

    val contactos: List<Contacto> = listOf(
        Contacto(
            nombre = "la chona",
            telefono = "+52 55 1234 5678",
            fotoRes = R.drawable.ic_avatar_1,
            direccion = "Av. Insurgentes Sur 3000, Col. Insurgentes Mixcoac, CDMX"
        ),
        Contacto(
            nombre = "Carlos",
            telefono = "+52 55 2345 6789",
            fotoRes = R.drawable.ic_avatar_2,
            direccion = "Paseo de la Reforma 222, Col. Juárez, CDMX"
        ),
        Contacto(
            nombre = "charly",
            telefono = "+52 55 3456 7890",
            fotoRes = R.drawable.ic_avatar_3,
            direccion = "Av. Universidad 3000, Col. Copilco, CDMX"
        ),
        Contacto(
            nombre = "José jose",
            telefono = "+52 55 4567 8901",
            fotoRes = R.drawable.ic_avatar_4,
            direccion = "Blvd. Adolfo López Mateos 1515, León, Guanajuato"
        ),
        Contacto(
            nombre = "Taylor",
            telefono = "+52 55 5678 9012",
            fotoRes = R.drawable.ic_avatar_5,
            direccion = "Av. Revolución 1425, Col. Mixcoac, CDMX"
        ),
        Contacto(
            nombre = "la chalupa",
            telefono = "+52 55 6789 0123",
            fotoRes = R.drawable.ic_avatar_6,
            direccion = "Calle Madero 47, Centro Histórico, CDMX"
        ),
        Contacto(
            nombre = "Sofía",
            telefono = "+52 55 7890 1234",
            fotoRes = R.drawable.ic_avatar_7,
            direccion = "Av. Tecnológico 2850, Monterrey, Nuevo León"
        ),
        Contacto(
            nombre = "valeria",
            telefono = "+52 55 8901 2345",
            fotoRes = R.drawable.ic_avatar_8,
            direccion = "Av. Chapultepec 236, Col. Roma Norte, CDMX"
        )
    )
}
