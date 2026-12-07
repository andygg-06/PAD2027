package com.app.pad2627.features.user.domain.model

import kotlinx.serialization.Serializable

/*  =============== MODELO PRINCIPAL DEL USUARIO ===============
    - User -> data class
    - Rol -> enum class
 */

@Serializable
data class User(
    /* Contiene los datos principales del usuario.
        - Datos de inicio de sesión: id, email, rol
        - Preferencias de ajustes
        - Información básica
        - Información sobre salud y gustos
     */

    // ---------- Datos de inicio de sesión ----------
    var id: String, // se asigna un ID aleatorio, no se puede cambiar
    var email: String, // no se puede cambiar
    val rol: Rol = Rol.CLIENT, // rol del usuario
//    val joinDate: Long, // fecha de registro (posible)

    // ---------- Datos del usuario básicos, salud y preferencias gastronómicas ----------
    val basicInfo: UserBasicInfo,
//    val healthProfile: HealthProfile = HealthProfile(),
//    val gastroPref: GastroPref = GastroPref(),
)

enum class Rol {
    // Tipo de usuario
    CLIENT, // usuarios mayoritarios
    BUSINESS, // dueños de un servicio
}