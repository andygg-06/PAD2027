package com.app.pad2627.features.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.pad2627.core.session.Session
import com.app.pad2627.core.session.SessionManager
import com.app.pad2627.features.auth.domain.model.AuthSession
import com.app.pad2627.features.auth.domain.usecase.LoginUseCase
import com.app.pad2627.features.auth.domain.usecase.LogoutUseCase
import com.app.pad2627.features.auth.domain.usecase.RegisterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/*  ==================== LoginViewModel ===============
    Puente entre LoginScreen (UI) y la lógica de Session.
    Guarda y conserva el estado de la pantalla
    - Atiende las peticiones de la UI y llama a las acciones de Auth
 */
class AuthViewModel(
    // Se reciben por constructor los tres casos de uso + SessionManager
    private val login : LoginUseCase,
    private val register : RegisterUseCase,
    private val logout : LogoutUseCase,
    private val sessionManager: SessionManager,
) : ViewModel() {

    // Se crea el estado interno
    private val _state = MutableStateFlow(AuthState()) // modificable y privado
    val state = _state.asStateFlow() // solo lectura

    /*  ---------- onAction ----------
        Recibe lo que hace el usuario y decide que ejecutar
     */
    fun onAction(action : AuthAction) {
        when (action) {
            /*  Comprueba el tipo, cambia el estado de forma segura (donde it es el estado actual)
                y con it.copy() crea un estado nuevo con el nuevo email/password y error=null, sin
                modificar el estado existente. Se comparan para saber qué redibujar.
             */
            is AuthAction.EmailChanged ->
                _state.update { it.copy(email = action.value, error = null) }

            is AuthAction.PasswordChanged ->
                _state.update { it.copy(password = action.value, error = null) }

            /*  Al ser data object se comparan directamente con el objeto, se lee el estado actual
                y se llaman a las funciones correspondientes.
             */
            AuthAction.LoginClicked ->
                submit { login(state.value.email, state.value.password) }

            AuthAction.RegisterClicked ->
                submit { register(state.value.email, state.value.password) }

            AuthAction.LogoutClicked -> viewModelScope.launch {
                logout()
                sessionManager.end() // cierra la sesión
                _state.value = AuthState() // vacía el formulario
            }
        }
    }

    /*  ---------- submit ----------
        Lógica compartida de login y register, pone la carga, ejecuta la llamada y
        gestiona éxito o error.
        Ejecuta el AuthRepository.invoke() correspondiente
     */
    private fun submit(call : suspend () -> Result<AuthSession>) = viewModelScope.launch {
        _state.update { it.copy(loading = true, error = null) }
        call()
            .onSuccess { session -> // éxito -> se inicia la sesión
                sessionManager.start(Session(session.userId, session.email))
                _state.update { it.copy(loading = false, password = "") }
            }
            .onFailure { e -> // fallo -> salta mensaje de error
                _state.update { it.copy(loading = false, error = e.message) }
            }
    }
}