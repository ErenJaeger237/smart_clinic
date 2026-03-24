package com.smartclinic.presentation.viewmodel

import com.smartclinic.domain.model.Appointment
import com.smartclinic.domain.usecase.GetAppointmentsUseCase
import com.smartclinic.domain.usecase.GetDoctorsUseCase
import com.smartclinic.domain.usecase.GetPatientsUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDateTime

data class DashboardState(
    val totalPatients: Int = 0,
    val totalDoctors: Int = 0,
    val upcomingAppointments: List<Appointment> = emptyList(),
    val isLoading: Boolean = true
)

class DashboardViewModel(
    private val getPatients: GetPatientsUseCase,
    private val getDoctors: GetDoctorsUseCase,
    private val getAppointments: GetAppointmentsUseCase
) {
    private val viewModelScope = CoroutineScope(Dispatchers.Main)

    private val _state = MutableStateFlow(DashboardState())
    val state: StateFlow<DashboardState> = _state.asStateFlow()

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            combine(
                getPatients(),
                getDoctors(),
                getAppointments()
            ) { patients, doctors, appointments ->
                DashboardState(
                    totalPatients = patients.size,
                    totalDoctors = doctors.size,
                    upcomingAppointments = appointments
                        .filter { it.dateTime.isAfter(LocalDateTime.now()) }
                        .sortedBy { it.dateTime }
                        .take(5),
                    isLoading = false
                )
            }.catch {
                // Handle error state if necessary
                _state.value = _state.value.copy(isLoading = false)
            }.collect {
                _state.value = it
            }
        }
    }
}
