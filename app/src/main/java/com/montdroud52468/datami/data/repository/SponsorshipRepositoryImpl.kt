package com.montdroud52468.datami.data.repository

import android.content.Context
import android.util.Log
import com.datami.smi.SdReason
import com.datami.smi.SmiSdk
import com.datami.smi.SmiVpnSdk
import com.datami.smi.SdState
import com.montdroud52468.datami.domain.repository.SponsorshipRepository
import com.montdroud52468.datami.presentacion.DatamiApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SponsorshipRepositoryImpl(private val context: Context) : SponsorshipRepository {
    private val apiKey = "ak-215cbe30-a6a8-4a5b-8c96-ea660f28a6f4"

    override fun startSponsorship(onStateChanged: (String, Boolean, Boolean) -> Unit) {

        CoroutineScope(Dispatchers.Main).launch {
            DatamiApp.sdkResultFlow.collectLatest { result ->
                result?.let {
                    // Si el SDK dice que no hay despliegue, es problema del Portal
                    if (it.sdState == SdState.SD_NOT_AVAILABLE) {
                        Log.e("DatamiDEBUG", "BLOQUEO: ${it.sdReason}")
                    }

                    val message = when (it.sdState) {
                        SdState.SD_AVAILABLE -> "Patrocinio Activo"
                        SdState.SD_NOT_AVAILABLE -> "No disponible: ${it.sdReason}"
                        SdState.WIFI -> "Pausado (WiFi)"
                        else -> "Conectando..."
                    }
                    onStateChanged(message, it.sdState == SdState.SD_AVAILABLE, it.sdState == SdState.SD_NOT_AVAILABLE)
                }
            }
        }

        // Solo iniciamos si el SDK ya se registró
        SmiVpnSdk.startSponsoredData()
    }

    override fun stopSponsorship() {
        SmiVpnSdk.stopSponsoredData()
    }

    override fun getSessionAnalytics(): String {
        return try {
            val usage = SmiSdk.getAnalytics().getSdDataUsage()
            "Datos patrocinados: $usage MB"
        } catch (e: Exception) {
            "Consumo: 0 MB"
        }
    }

    override fun updateIdentification(userId: String, tags: List<String>) {
        try {
            // actualizacion el ID y los tags en tiempo de ejecución
            SmiVpnSdk.updateUserId(userId)
            // Convertimos a ArrayList
            SmiVpnSdk.updateUserTag(ArrayList(tags))
        } catch (e: Exception) {
            Log.e("DatamiRepo", "Error actualizando ID: ${e.message}")
        }
    }

    override fun getSponsoredUrl(url: String): String {
        return try {
            // SmiSdk firma la URL
            val result = SmiSdk.getSDAuth(apiKey, context, url, "")
            result.url ?: url
        } catch (e: Exception) {
            url
        }
    }
}