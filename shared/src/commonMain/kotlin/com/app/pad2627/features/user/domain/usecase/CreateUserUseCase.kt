package com.app.pad2627.features.user.domain.usecase

import com.app.pad2627.features.user.domain.model.User
import com.app.pad2627.features.user.domain.repository.UserRepository

class CreateUserUseCase(private val repo: UserRepository) {
    /*  Función que permite llamar al objeto CreateUser como si fuera una
        función.
     */
    suspend operator fun invoke(user: User) = repo.createUser(user)
}