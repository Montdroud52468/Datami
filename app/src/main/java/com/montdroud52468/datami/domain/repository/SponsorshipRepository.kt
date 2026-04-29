package com.montdroud52468.datami.domain.repository

interface SponsorshipRepository {
    /**
     * Inicia el proceso de patrocinio y escucha los cambios de estado del SDK.
     * @param onStateChanged Callback que devuelve: (mensaje, esExitoso, esError)
     */
    fun startSponsorship(onStateChanged: (String, Boolean, Boolean) -> Unit)

    /**
     * Detiene el túnel VPN y el patrocinio de datos.
     */
    fun stopSponsorship()

    /**
     * Obtiene las estadísticas de consumo de datos patrocinados de la sesión actual.
     */
    fun getSessionAnalytics(): String

    /**
     * Actualiza la identidad del usuario y sus etiquetas en el SDK.
     */
    fun updateIdentification(userId: String, tags: List<String>)

    /**
     * Firma una URL para que el tráfico de ese dominio sea patrocinado (si aplica).
     */
    fun getSponsoredUrl(url: String): String
}