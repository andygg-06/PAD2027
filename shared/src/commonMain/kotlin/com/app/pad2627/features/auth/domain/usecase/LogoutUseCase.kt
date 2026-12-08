package com.app.pad2627.features.auth.domain.usecase

import com.app.pad2627.features.auth.domain.repository.AuthRepository

class LogoutUseCase(private val repo : AuthRepository) {
    // Acción "Registrar cuenta"
    suspend operator fun invoke() = repo.logout()
}