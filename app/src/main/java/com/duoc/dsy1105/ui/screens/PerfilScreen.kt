package com.duoc.dsy1105.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.runtime.collectAsState
import com.duoc.dsy1105.repository.UsuarioRepository
import com.duoc.dsy1105.viewmodel.LoginViewModel
import kotlinx.coroutines.launch

@Composable
fun PerfilScreen(
    navController: NavController,
    loginViewModel: LoginViewModel
) {
    val usuario by loginViewModel.usuario.collectAsState()

    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }
    var nuevaClave by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf<String?>(null) }

    val context = LocalContext.current
    val repository = remember { UsuarioRepository(context) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(usuario) {
        usuario?.let {
            nombre = it.nombre
            email = it.email
            area = it.area
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Mi perfil",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = area,
            onValueChange = { area = it },
            label = { Text("Área") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nuevaClave,
            onValueChange = { nuevaClave = it },
            label = { Text("Nueva contraseña (opcional)") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        usuario?.let { usuarioActual ->
            Text(
                text = "Perfil: ${usuarioActual.perfil}",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    scope.launch {
                        val error = repository.actualizarPerfilPropio(
                            usuarioId = usuarioActual.id.toLong(),
                            nombre = nombre,
                            email = email,
                            area = area,
                            nuevaClave = nuevaClave.ifBlank { null }
                        )

                        if (error == null) {
                            loginViewModel.actualizarSesion(nombre.trim(), email.trim(), area.trim())
                        }

                        mensaje = error ?: "Perfil actualizado correctamente"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar cambios")
            }
        }

        mensaje?.let {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = it,
                color = if (it == "Perfil actualizado correctamente")
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(
            onClick = { navController.popBackStack() }
        ) {
            Text("Volver")
        }
    }
}