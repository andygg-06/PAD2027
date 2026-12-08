package com.app.pad2627.features.auth.domain.repository

import pad2627.shared.generated.resources.Res


/* =============== INTERFAZ AUTH ===============
    Indica las operaciones que autentificación que necesita la app (no su
    definición):
 */

interface AuthRepository {
    suspend fun login(email: String, password: String)
}