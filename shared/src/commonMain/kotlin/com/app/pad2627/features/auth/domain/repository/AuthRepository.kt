package com.app.pad2627.features.auth.domain.repository

import com.app.pad2627.features.auth.domain.model.AuthSession
import pad2627.shared.generated.resources.Res


/* =============== INTERFAZ AUTH ===============
    Indica las operaciones que autentificación que necesita la app (no su
    definición):
    - login: para iniciar sesión si hay cuenta existente
    - register: para registrar y crear una nueva cuenta
    - logout: cerrar sesión
 */

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<AuthSession>
    suspend fun register(email: String, password: String): Result<AuthSession>
    suspend fun logout()
}