package com.app.pad2627.features.user.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class UserBasicInfo(
    /* Contiene los datos básicos del usuario:
        - Información personal
        - Nombre de usuario
        - Información biográfica
     */

    // ---------- Información personal básica ----------
    val name: String,
    val surname: String,
//    val birthDate: Long, // tipo fecha
//    val age: Int, // se calcula automáticamente usando birthDate (investigar)

    // ---------- Información visible  ----------
    val username: String,
    val photoURL: String? = null,
    val bio: String = "",
)
