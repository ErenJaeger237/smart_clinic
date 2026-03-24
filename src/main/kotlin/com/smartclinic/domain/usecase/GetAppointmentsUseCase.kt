package com.smartclinic.domain.usecase

import com.smartclinic.domain.model.Appointment
import com.smartclinic.domain.repository.AppointmentRepository
import kotlinx.coroutines.flow.Flow

class GetAppointmentsUseCase(private val repository: AppointmentRepository) {
    operator fun invoke(): Flow<List<Appointment>> = repository.getAllAppointments()
}
