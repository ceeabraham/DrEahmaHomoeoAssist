package com.ceeabraham.dreahma.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ceeabraham.dreahma.data.local.AppDatabase
import com.ceeabraham.dreahma.data.local.Patient
import com.ceeabraham.dreahma.data.repository.PatientRepository
import com.ceeabraham.dreahma.domain.PatientInputValidator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PatientViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = PatientRepository(AppDatabase.getInstance(application))

    val patients: StateFlow<List<Patient>> = repository.patients.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun addPatient(name: String) {
        val validationError = PatientInputValidator.validateName(name)
        if (validationError != null) {
            _error.value = validationError
            return
        }

        _error.value = null
        viewModelScope.launch {
            repository.addPatient(Patient(name = name.trim()))
        }
    }

    fun deletePatientWithAcknowledgement(
        patientId: Long,
        doctorAcknowledgement: String,
        relatedDataWarningAccepted: Boolean
    ) {
        viewModelScope.launch {
            try {
                repository.deletePatientWithAcknowledgement(
                    patientId = patientId,
                    doctorAcknowledgement = doctorAcknowledgement,
                    relatedDataWarningAccepted = relatedDataWarningAccepted
                )
                _error.value = null
            } catch (exception: IllegalArgumentException) {
                _error.value = exception.message
            }
        }
    }
}
