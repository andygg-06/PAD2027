package com.app.pad2627.features.auth.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.app.pad2627.features.auth.presentation.AuthAction
import com.app.pad2627.features.auth.presentation.AuthState
import com.app.pad2627.features.auth.presentation.AuthViewModel
import org.jetbrains.compose.resources.stringResource
import pad2627.shared.generated.resources.Res
import pad2627.shared.generated.resources.login_email
import pad2627.shared.generated.resources.login_password

/*  ==================== LoginScreenRoot ===============
    Conecta la pantalla con LoginViewModel
    - onGoToRegister es un lambda, no recibe ni devuelve nada
 */
@Composable
fun LogicScreenRoot(viewModel : AuthViewModel, onGoToRegister : () -> Unit) {
    val state by viewModel.state.collectAsState()
    // Lamamos a la pantalla pura
    LoginScreen(
        state,
        viewModel::onAction,
        onGoToRegister,
    )
}

/*  ==================== LoginScreen ===============
    Pantalla de login para poder iniciar sesión.
    - Insertar el email
    - Insertar la contraseña
 */
@Composable
fun LoginScreen(
    state : AuthState, // datos a mostrar
    onAction : (AuthAction) -> Unit, // avisa de lo que hace el usuario
    onGoToRegister: () -> Unit, // se llama al pulsar "Crear cuenta"
) {
    /*  ---------- Contenedor columna ----------
        Ocupa entero del ancho y alto disponibles, deja margen para las barras del sistema.
        Margen interior de 24dp
     */
    Column(
        modifier = Modifier.fillMaxSize().safeContentPadding().padding(24.dp),
        /*  Colocación de los hijos: 12dp de separación entre ellos
            y centrados verticalmente y horizontalmente
         */
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Campo de texto con borde para insertar el email
        OutlinedTextField(
            value = state.email,
            onValueChange = { onAction(AuthAction.EmailChanged(it)) },
            label = { Text(stringResource(Res.string.login_email)) },
            singleLine = true,
        )

        // Campo de texto con borde para insertar contraseña
        OutlinedTextField(
            value = state.password,
            onValueChange = { onAction(AuthAction.PasswordChanged(it)) },
            label = { Text(stringResource(Res.string.login_password))},
            singleLine = true,
        )
    }
}

/*

 */
@Preview
@Composable
private fun LoginScreenPreview() {
    MaterialTheme {
        LoginScreen(
            state = AuthState(),
            onAction = {},
            onGoToRegister = {},
        )
    }
}