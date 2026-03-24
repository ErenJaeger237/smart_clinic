package com.smartclinic.domain.repository

import com.smartclinic.domain.model.Appointment
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface AppointmentRepository {
    fun getAllAppointments(): Flow<List<Appointment>>
    suspend fun getAppointmentById(id: UUID): Appointment?
    suspend fun addAppointment(appointment: Appointment)
    suspend fun updateAppointment(appointment: Appointment)
    suspend fun deleteAppointment(id: UUID)
    fun getAppointmentsByPatientId(patientId: UUID): Flow<List<Appointment>>
    fun getAppointmentsByDoctorId(doctorId: UUID): Flow<List<Appointment>>
}
