package com.app.pad2627.features.user.domain.model

import com.app.pad2627.core.model.Allergies
import com.app.pad2627.core.model.BudgetRange
import com.app.pad2627.core.model.CuisineType
import com.app.pad2627.core.model.DietType
import com.app.pad2627.core.model.LocalType
import kotlinx.serialization.Serializable

/*  ==================== User ====================
    Contiene los datos principales del usuario.
    - Datos de inicio de sesión: id, email, rol
    - Preferencias de ajustes
    - Información básica
    - Información sobre salud y gustos
 */
@Serializable
data class User(
    // ---------- Datos de inicio de sesión ----------
    val id: String, // se asigna un ID aleatorio desde Auth
    val rol: Rol = Rol.CLIENT, // rol del usuario
//    val joinDate: Long, // fecha de registro (posible)

    // ---------- Datos del usuario básicos, salud y preferencias gastronómicas ----------
    val basicInfo: UserBasicInfo,
    val healthProfile: HealthProfile = HealthProfile(),
    val gastroPref: GastroPref = GastroPref(),
)

// ==================== Rol ====================
enum class Rol {
    CLIENT, // usuarios mayoritarios
    BUSINESS, // dueños de un servicio
}

/*  ==================== UserBasicInfo ===============
    Contiene los datos básicos del usuario:
    - Información personal
    - Nombre de usuario
    - Información biográfica
 */
@Serializable
data class UserBasicInfo(
    // ---------- Información personal básica ----------
    val name: String,
    val surname: String,
//    val birthDate: Long, // tipo fecha
//    val age: Int, // se calcula automáticamente usando birthDate (investigar)

    // ---------- Información visible ----------
    val username: String,
    val photoURL: String? = null,
    val bio: String = "",
)

/*  ==================== HealthProfile ====================
    Contiene la información de salud del usuario
    - Tipo de dieta
    - Lista de alergias (sin repetición)
 */
@Serializable
data class HealthProfile(
    val diet: DietType = DietType.NONE, // por defecto
    val allergies: Set<Allergies> = emptySet(),
)

/*  ==================== GastroPref ====================
    Contiene las preferencias gastronómicas del usuario
    - Rango de presupuesto
    - Tipos de locales (lista sin repeticiones)
    - Tipo de cocinas favoritas (lista sin repetición)
 */
@Serializable
data class GastroPref(

    val budgetRange: BudgetRange = BudgetRange.ECONOMIC,
    val localType: LocalType = LocalType.BAR,
    val favCuisine: Set<CuisineType> = emptySet(),
)