package com.app.pad2627.features.user.domain.repository

import com.app.pad2627.features.user.domain.model.User

/*  =============== Interfaz user ===============
 *  Indica las operaciones para user
 */
interface UserRepository {
    suspend fun getUser(id : String) : User?
    suspend fun createUser(user : User)
    suspend fun updateUser(user : User)
}