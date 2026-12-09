package com.app.pad2627.features.auth.presentation

/*  ==================== AuthAction ====================
    Contiene las posibles acciones que puede hacer el usuario
 */
sealed interface AuthAction {
    data class EmailChanged(val value : String) : AuthAction
    data class PasswordChanged(val value : String) : AuthAction

    // Pulsaciones sin datos
    data object LoginClicked : AuthAction
    data object LogoutClicked : AuthAction
    data object RegisterClicked : AuthAction
}