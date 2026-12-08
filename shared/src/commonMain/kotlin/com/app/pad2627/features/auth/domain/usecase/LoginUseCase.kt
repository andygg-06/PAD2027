package com.app.pad2627.features.auth.domain.usecase

import com.app.pad2627.features.auth.domain.repository.AuthRepository

class LoginUseCase(private val repo : AuthRepository) {
    // Acción "Iniciar sesión"
    suspend operator fun invoke(email : String, password : String) = repo.login(email, password)
}