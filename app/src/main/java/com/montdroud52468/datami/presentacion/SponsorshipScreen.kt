package com.montdroud52468.datami.presentacion

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun SponsorshipScreen(viewModel: SponsorshipViewModel) {
    val isActive by viewModel.isActive.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()
    val statusColor by viewModel.statusColor.collectAsStateWithLifecycle()
    var showWebView by remember { mutableStateOf(false) }

    if (showWebView) {
        Column(modifier = Modifier.fillMaxSize()) {
            Button(onClick = { showWebView = false }, modifier = Modifier.padding(8.dp)) {
                Text("Volver al Control")
            }
            // CARGA DE URL
            SponsoredWebScreen(url = "https://www.google.com")
        }
    } else {
        //VISTA DE PANTALLA PARA LA CONECCION
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = statusMessage,
                color = statusColor,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { viewModel.onToggleSponsorship() },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isActive) Color.Red else MaterialTheme.colorScheme.primary
                )
            ) {
                Text(if (isActive) "Detener Patrocinio" else "Iniciar Navegación Gratis")
            }

            // BOTÓN NUEVO: APARECE SI NOS CONECTAMOS
            if (isActive) {
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { showWebView = true },
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                ) {
                    Text("Abrir Navegador Patrocinado")
                }
            }
        }
    }
}

@Composable
fun SponsoredWebScreen(url: String) {
    androidx.compose.ui.viewinterop.AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            MySponsoredWebView(context).apply {
                loadSponsoredUrl(url)
            }
        },
        update = { webView ->
        }
    )
}