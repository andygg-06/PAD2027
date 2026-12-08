package com.app.pad2627.features.user.domain.model

import com.app.pad2627.core.model.BudgetRange
import com.app.pad2627.core.model.LocalType
import com.app.pad2627.core.model.CuisineType
import kotlinx.serialization.Serializable

@Serializable
data class GastroPref(
    /* Contiene las preferencias gastronómicas del usuario
        - Rango de presupuesto
        - Tipos de locales (lista sin repeticiones)
        - Tipo de cocinas favoritas (lista sin repetición)
     */

    val budgetRange: BudgetRange = BudgetRange.ECONOMIC,
    val localType: LocalType = LocalType.BAR,
    val favCuisine: Set<CuisineType> = emptySet(),
)
