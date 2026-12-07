package com.app.pad2627.features.user.domain.model

data class HealthProfile(
    /* Contiene la información de salud del usuario
        - Tipo de dieta
        - Lista de alergias (sin repetición)
     */
    val diet: DietType = DietType.NONE,
    val allergies: Set<Allergies> = emptySet(),
)
