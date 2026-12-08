package com.app.pad2627.features.auth.domain.usecase

import com.app.pad2627.features.auth.domain.repository.AuthRepository

class RegisterUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(email: String, password: String) =
        repo.register(email, password)
}