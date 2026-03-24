package com.smartclinic.domain.usecase

import com.smartclinic.domain.model.Appointment
import com.smartclinic.domain.repository.AppointmentRepository

class ScheduleAppointmentUseCase(private val repository: AppointmentRepository) {
    suspend operator fun invoke(appointment: Appointment) = repository.addAppointment(appointment)
}
