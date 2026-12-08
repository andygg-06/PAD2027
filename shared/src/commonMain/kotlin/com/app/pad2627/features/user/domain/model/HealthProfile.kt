package com.app.pad2627.features.user.domain.model

import com.app.pad2627.core.model.Allergies
import com.app.pad2627.core.model.DietType
import kotlinx.serialization.Serializable

@Serializable
data class HealthProfile(
    /* Contiene la información de salud del usuario
        - Tipo de dieta
        - Lista de alergias (sin repetición)
     */
    val diet: DietType = DietType.NONE, // por defecto
    val allergies: Set<Allergies> = emptySet(),
)
