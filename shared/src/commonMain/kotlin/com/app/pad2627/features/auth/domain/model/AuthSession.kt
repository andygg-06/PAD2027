package com.app.pad2627.features.auth.domain.model

data class AuthSession(
    /*  Contiene los credenciales para poder crear la cuenta
     */
    val userId: String, // id único para cada usuario
    val email: String,
)