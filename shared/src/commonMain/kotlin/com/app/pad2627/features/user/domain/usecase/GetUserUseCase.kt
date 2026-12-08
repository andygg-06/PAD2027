package com.app.pad2627.features.user.domain.usecase

import com.app.pad2627.features.user.domain.repository.UserRepository


class GetUserUseCase(private val repo : UserRepository) {
    suspend operator fun invoke(id : String) = repo.getUser(id)
}