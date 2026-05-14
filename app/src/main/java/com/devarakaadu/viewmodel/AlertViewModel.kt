package com.devarakaadu.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.devarakaadu.database.AppDatabase
import com.devarakaadu.model.Alert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AlertViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).alertDao()

    private val _alerts = MutableStateFlow<List<Alert>>(emptyList())
    val alerts: StateFlow<List<Alert>> = _alerts

    fun insert(alert: Alert) {
        viewModelScope.launch {
            dao.insert(alert)
            println("ALERT SAVED: $alert")   // 👈 add this
            loadAlerts()
        }
    }

    fun loadAlerts() {
        viewModelScope.launch {
            _alerts.value = dao.getAllAlerts()
        }
    }
}