package com.montdroud52468.datami.presentacion

import android.app.Application
import android.util.Log
import com.datami.smi.SdStateChangeListener
import com.datami.smi.SmiResult
import com.datami.smi.SmiVpnSdk
import com.datami.smi.internal.MessagingType
import com.montdroud52468.datami.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class DatamiApp : Application(), SdStateChangeListener {

    companion object {
        private val _sdkResultFlow = MutableStateFlow<SmiResult?>(null)
        val sdkResultFlow = _sdkResultFlow.asStateFlow()
    }

    override fun onCreate() {
        super.onCreate()

        val apiKey = "ak-215cbe30-a6a8-4a5b-8c96-ea660f28a6f4"
        try {
            SmiVpnSdk.initSponsoredData(
                apiKey,
                this,
                R.drawable.ic_launcher_background,
                MessagingType.BOTH,
                false, // Mantenlo en false aquí
                3,
                true,
                arrayListOf(""),//bloqueos de urls
                ""
            )
        } catch (e: Exception) {
            Log.e("Datami", "Error en init: ${e.message}")
        }
    }

    override fun onChange(smiResult: SmiResult) {
        Log.d("DatamiDEBUG", "Razón de No Disponible: ${smiResult.sdReason}")
        _sdkResultFlow.value = smiResult
    }
}