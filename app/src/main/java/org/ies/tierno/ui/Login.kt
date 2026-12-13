package org.ies.tierno.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ies.tierno.R
import org.ies.tierno.ui.theme.Cobre
import org.ies.tierno.ui.theme.FondoCampo
import org.ies.tierno.ui.theme.Vino

@Composable
fun Login(onRegistro: () -> Unit) {
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var mostrarContrasena by remember { mutableStateOf(false) }
    var recordarCorreo by remember { mutableStateOf(false) }
    var mensajeRecuperacion by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LogoDescorcha()
        Spacer(modifier = Modifier.height(28.dp))
        Text(text = "Iniciar sesión", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo electrónico") },
            leadingIcon = { Icon(Icons.Filled.Email, contentDescription = "Correo") },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = FondoCampo,
                unfocusedContainerColor = FondoCampo,
                focusedIndicatorColor = Vino,
                unfocusedIndicatorColor = Cobre,
                cursorColor = Vino
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text("Contraseña") },
            leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = "Contraseña") },
            visualTransformation = if (mostrarContrasena) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = {
                IconButton(onClick = { mostrarContrasena = !mostrarContrasena }) {
                    Icon(
                        imageVector = if (mostrarContrasena) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                        contentDescription = if (mostrarContrasena) "Ocultar contraseña" else "Mostrar contraseña"
                    )
                }
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = FondoCampo,
                unfocusedContainerColor = FondoCampo,
                focusedIndicatorColor = Vino,
                unfocusedIndicatorColor = Cobre,
                cursorColor = Vino
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = recordarCorreo,
                onCheckedChange = { recordarCorreo = it }
            )
            Text(text = "Recordar correo")
        }

        TextButton(
            onClick = {
                mensajeRecuperacion = if (correo.isBlank()) {
                    "Escribe tu correo para recuperar la contraseña."
                } else {
                    "La recuperación por correo estará disponible más adelante."
                }
            }
        ) {
            Text("¿Olvidaste tu contraseña?")
        }
        if (mensajeRecuperacion.isNotEmpty()) {
            Text(text = mensajeRecuperacion)
        }

        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Entrar")
        }
        Button(onClick = onRegistro, modifier = Modifier.fillMaxWidth()) {
            Text("Crear una cuenta")
        }
    }
}

@Composable
fun LogoDescorcha() {
    Image(
        painter = painterResource(id = R.drawable.descorcha_logo),
        contentDescription = "Logo de Descorcha",
        modifier = Modifier.size(240.dp)
    )
    Spacer(modifier = Modifier.height(20.dp))
    Text(text = "DESCORCHA", fontSize = 26.sp, fontWeight = FontWeight.Bold)
    Text(text = "Tu bodega, Colecciona, Gestiona, Descubre...  ")
}
