package com.montdroud52468.datami.presentacion

import android.content.Context
import android.webkit.WebChromeClient
import android.webkit.WebViewClient
import com.datami.webview.SmiWebView
class MySponsoredWebView(context: Context) : SmiWebView(context) {

    init {
        // 1. Configuramos los clientes básicos necesarios para el renderizado
        webViewClient = WebViewClient()
        webChromeClient = WebChromeClient()
        settings.javaScriptEnabled = true

        settings.apply {
            javaScriptEnabled = true          // Permitir JS para sitios interactivos
            domStorageEnabled = true          // Necesario para muchos sitios modernos
            loadWithOverviewMode = true
            useWideViewPort = true
            supportZoom()
        }

        // 3. Ajustes de visualización
        scrollBarStyle = SCROLLBARS_INSIDE_OVERLAY
    }

    /**
     * Helper para cargar URLs de forma segura
     */
    fun loadSponsoredUrl(url: String) {
        if (url.isNotEmpty()) {
            loadUrl(url)
        }
    }
}