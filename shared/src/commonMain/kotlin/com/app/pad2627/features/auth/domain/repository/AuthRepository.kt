package com.app.pad2627.features.auth.domain.repository

import com.app.pad2627.features.auth.domain.model.AuthSession


/*  =============== Interfaz Auth ===============
 *  Indica las operaciones que autentificación que necesita la app (no su definición)
 */
interface AuthRepository {
    // Comprueba si existen las credenciales (email y password) y devuelve quién es
    suspend fun login(email : String, password : String): Result<AuthSession>

    // Crea una cuenta nueva y devuelve el nuevo ID
    suspend fun register(email : String, password : String): Result<AuthSession>

    // Cierra la sesión
    suspend fun logout()
}