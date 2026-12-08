package com.app.pad2627.features.auth.domain.usecase

import com.app.pad2627.features.auth.domain.repository.AuthRepository

class RegisterUseCase(private val repo: AuthRepository) {
    /*  Función que permite llamar al objeto RegisterUseCase como si fuera una
        función.
     */
    suspend operator fun invoke(email: String, password: String) =
        repo.register(email, password)
}