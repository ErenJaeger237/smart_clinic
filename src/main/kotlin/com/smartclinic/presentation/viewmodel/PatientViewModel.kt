package com.smartclinic.presentation.viewmodel

import com.smartclinic.domain.model.Patient
import com.smartclinic.domain.usecase.AddPatientUseCase
import com.smartclinic.domain.usecase.GetPatientsUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class PatientState(
    val patients: List<Patient> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = true
)

class PatientViewModel(
    private val getPatientsUseCase: GetPatientsUseCase,
    private val addPatientUseCase: AddPatientUseCase
) {
    private val viewModelScope = CoroutineScope(Dispatchers.Main)

    private val _state = MutableStateFlow(PatientState())
    val state: StateFlow<PatientState> = _state.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    init {
        loadPatients()
    }

    private fun loadPatients() {
        viewModelScope.launch {
            combine(
                getPatientsUseCase(),
                _searchQuery
            ) { patients, query ->
                val filtered = if (query.isBlank()) {
                    patients
                } else {
                    patients.filter { it.name.contains(query, ignoreCase = true) }
                }
                PatientState(patients = filtered, searchQuery = query, isLoading = false)
            }.catch {
                _state.value = _state.value.copy(isLoading = false)
            }.collect {
                _state.value = it
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun addPatient(patient: Patient) {
        viewModelScope.launch {
            addPatientUseCase(patient)
            // No need to manually refresh, the flow will automatically update
        }
    }
}
