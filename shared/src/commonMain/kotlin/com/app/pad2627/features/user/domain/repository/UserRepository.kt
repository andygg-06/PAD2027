package com.app.pad2627.features.user.domain.repository

import com.app.pad2627.features.user.domain.model.User

/*  =============== INTERFAZ USER ===============
    Indica las operaciones de user para:
    - getUser: obtener el ID del usuario
    - createUser: crear un usuario con su información
    - updateUser: actualizar los cambios que se producen en User
 */
interface UserRepository {
    suspend fun getUser(id: String): User?
    suspend fun createUser(user: User)
    suspend fun updateUser(user: User)
}