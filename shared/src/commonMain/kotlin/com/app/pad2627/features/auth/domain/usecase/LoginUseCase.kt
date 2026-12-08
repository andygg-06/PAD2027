package com.app.pad2627.features.auth.domain.usecase

import com.app.pad2627.features.auth.domain.repository.AuthRepository

class LoginUseCase(private val repo: AuthRepository) {
    /*  Función que permite llamar al objeto LoginUseCase como si fuera una
        función.
     */
    suspend operator fun invoke(email: String, password: String) =
        repo.login(email, password)
}