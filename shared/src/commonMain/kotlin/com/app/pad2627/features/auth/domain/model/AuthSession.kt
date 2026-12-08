package com.app.pad2627.features.auth.domain.model

/*  ==================== AuthSession ====================
 *  Contiene los credenciales para poder crear la cuenta
 */
data class AuthSession(
    val userId : String, // id único para cada usuario
    val email : String,
)