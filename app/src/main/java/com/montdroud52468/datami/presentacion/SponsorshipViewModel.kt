package com.montdroud52468.datami.presentacion

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.montdroud52468.datami.domain.repository.SponsorshipRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SponsorshipViewModel(private val repository: SponsorshipRepository) : ViewModel() {

    private val _isActive = MutableStateFlow(false)
    val isActive = _isActive.asStateFlow()

    private val _statusMessage = MutableStateFlow("Listo para conectar")
    val statusMessage = _statusMessage.asStateFlow()

    private val _statusColor = MutableStateFlow(Color.Gray)
    val statusColor = _statusColor.asStateFlow()

    fun onToggleSponsorship() {
        viewModelScope.launch {
            if (_isActive.value) {
                repository.stopSponsorship()
                _isActive.value = false
                _statusMessage.value = "Desconectado"
                _statusColor.value = Color.Gray
            } else {
                _statusMessage.value = "Conectando..."
                repository.startSponsorship { msg, success, error ->
                    _statusMessage.value = msg
                    _isActive.value = success
                    _statusColor.value = if (success) Color(0xFF4CAF50) else if (error) Color.Red else Color.Blue
                }
            }
        }
    }
}