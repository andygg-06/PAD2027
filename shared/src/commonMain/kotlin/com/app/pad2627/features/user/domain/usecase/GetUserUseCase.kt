package com.app.pad2627.features.user.domain.usecase

import com.app.pad2627.features.user.domain.repository.UserRepository


class GetUserUseCase(private val repo: UserRepository) {
    /*  Función que permite llamar al objeto GetUser como si fuera una
        función.
     */
    suspend operator fun invoke(id: String) = repo.getUser(id)
}