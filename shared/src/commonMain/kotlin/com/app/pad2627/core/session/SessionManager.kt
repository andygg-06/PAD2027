package com.app.pad2627.core.session

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/*  ==================== SessionManager ====================
    Guarda quien es el usuario actual
    - Auth lo llama cuando login o register -> éxito
    - User lee el ID de SessionManager para cargar o crear el perfil
    - App.kt decide que pantalla mostrar según haya sesión o no
 */
class SessionManager {
    private val _session = MutableStateFlow<Session?>(null)
    val session = _session.asStateFlow()

    // Guarda la sesión (llamada tras un login o registro correcto)
    fun start(session: Session) { _session.value = session }

    // Borra la sesión (la cierra)
    fun end() { _session.value = null }
}