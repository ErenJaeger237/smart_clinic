package com.smartclinic.presentation.viewmodel

import com.smartclinic.domain.model.Appointment
import com.smartclinic.domain.model.Doctor
import com.smartclinic.domain.model.Patient
import com.smartclinic.domain.usecase.GetAppointmentsUseCase
import com.smartclinic.domain.usecase.GetDoctorsUseCase
import com.smartclinic.domain.usecase.GetPatientsUseCase
import com.smartclinic.domain.usecase.ScheduleAppointmentUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class AppointmentState(
    val appointments: List<Appointment> = emptyList(),
    val patients: List<Patient> = emptyList(),
    val doctors: List<Doctor> = emptyList(),
    val isScheduling: Boolean = false
)

class AppointmentViewModel(
    private val getAppointmentsUseCase: GetAppointmentsUseCase,
    private val scheduleAppointmentUseCase: ScheduleAppointmentUseCase,
    private val getPatientsUseCase: GetPatientsUseCase,
    private val getDoctorsUseCase: GetDoctorsUseCase
) {
    private val _state = MutableStateFlow(AppointmentState())
    val state: StateFlow<AppointmentState> = _state.asStateFlow()

    private val viewModelScope = CoroutineScope(Dispatchers.Main)

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            combine(
                getAppointmentsUseCase(),
                getPatientsUseCase(),
                getDoctorsUseCase()
            ) { appointments, patients, doctors ->
                AppointmentState(
                    appointments = appointments.sortedByDescending { it.dateTime },
                    patients = patients,
                    doctors = doctors
                )
            }.collect {
                _state.value = it
            }
        }
    }

    fun scheduleAppointment(appointment: Appointment) {
        viewModelScope.launch {
            scheduleAppointmentUseCase(appointment)
            _state.update { it.copy(isScheduling = false) }
        }
    }

    fun toggleSchedulingDialog(show: Boolean) {
        _state.update { it.copy(isScheduling = show) }
    }
}
