package com.montdroud52468.datami

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.core.app.ActivityCompat
import com.montdroud52468.datami.data.repository.SponsorshipRepositoryImpl
import com.montdroud52468.datami.presentacion.SponsorshipScreen
import com.montdroud52468.datami.presentacion.SponsorshipViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.POST_NOTIFICATIONS,
                    Manifest.permission.READ_PHONE_STATE // AGREGAR ESTO
                ),
                101
            )
        }
        // Usamos applicationContext para que el repositorio no retenga la Activity
        val repository = SponsorshipRepositoryImpl(applicationContext)
        val viewModel = SponsorshipViewModel(repository)

        setContent {
            MaterialTheme {
                SponsorshipScreen(
                    viewModel = viewModel
                )
            }
        }
    }
}