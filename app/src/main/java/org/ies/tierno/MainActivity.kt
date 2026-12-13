package org.ies.tierno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.ies.tierno.ui.Login
import org.ies.tierno.ui.Registro
import org.ies.tierno.ui.theme.AppDescorchaTheme
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppDescorchaTheme {
                AplicacionContent()
            }
        }
    }
}

@Composable
fun AplicacionContent() {
    var mostrarRegistro by remember { mutableStateOf(false) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            if (mostrarRegistro) {
                Registro(onVolver = { mostrarRegistro = false })
            } else {
                Login(onRegistro = { mostrarRegistro = true })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AplicacionContentPreview() {
    AppDescorchaTheme {
        AplicacionContent()
    }
}
