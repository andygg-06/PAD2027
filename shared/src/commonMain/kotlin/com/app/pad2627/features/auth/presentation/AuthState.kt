package com.app.pad2627.features.auth.presentation

/*  ==================== AuthState ====================
    Agrupa lo que cambia en la pantalla en un solo objeto. Tienen valor por defecto, por
    lo que al crearse se crea vacío, sin cargar y sin error
    - email y password: los guarda en ViewModel, no en pantalla
    - loading: indica petición en curso
    - error: error -> mensaje, no error -> no mensaje
 */
data class AuthState(
    val email : String = "",
    val password :  String = "",
    val loading : Boolean = false,
    val error : String? = null,
)