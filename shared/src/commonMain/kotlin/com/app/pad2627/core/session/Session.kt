package com.app.pad2627.core.session

/*  ==================== Session ====================
    Datos básicos para el inicio de sesión. Para saber si la sesión
    está iniciada y de quién es.
 */
data class Session (
    val userId : String,
    val email : String,
)