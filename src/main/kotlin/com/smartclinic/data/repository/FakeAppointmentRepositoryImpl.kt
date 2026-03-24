package com.smartclinic.data.repository

import com.smartclinic.domain.model.Appointment
import com.smartclinic.domain.model.AppointmentStatus
import com.smartclinic.domain.repository.AppointmentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalDateTime
import java.util.UUID

class FakeAppointmentRepositoryImpl : AppointmentRepository {

    private val fakeAppointments = mutableListOf(
        Appointment(
            id = UUID.randomUUID(),
            patientId = UUID.fromString("a87b973e-3269-4564-9273-2e7dfd8b7a66"), // John Appleseed
            doctorId = UUID.fromString("c1d8a33a-3e3e-4e5a-b3b0-6a2d6e8a7b3c"), // Dr. Carter
            dateTime = LocalDateTime.now().plusHours(2),
            status = AppointmentStatus.SCHEDULED
        ),
        Appointment(
            id = UUID.randomUUID(),
            patientId = UUID.fromString("b98c084a-432a-485a-8380-66c3c54d1a21"), // Jane Doe
            doctorId = UUID.fromString("d2e9b44b-4f4f-5f6b-c4c1-7b3e7f9b8c4d"), // Dr. Adams
            dateTime = LocalDateTime.now().plusDays(1),
            status = AppointmentStatus.SCHEDULED
        )
    )

    override fun getAllAppointments(): Flow<List<Appointment>> {
        return flowOf(fakeAppointments)
    }

    override suspend fun getAppointmentById(id: UUID): Appointment? {
        return fakeAppointments.find { it.id == id }
    }

    override suspend fun addAppointment(appointment: Appointment) {
        fakeAppointments.add(appointment)
    }

    override suspend fun updateAppointment(appointment: Appointment) {
       val index = fakeAppointments.indexOfFirst { it.id == appointment.id }
        if (index != -1) {
            fakeAppointments[index] = appointment
        }
    }

    override suspend fun deleteAppointment(id: UUID) {
        fakeAppointments.removeAll { it.id == id }
    }

    override fun getAppointmentsByPatientId(patientId: UUID): Flow<List<Appointment>> {
        return flowOf(fakeAppointments.filter { it.patientId == patientId })
    }

    override fun getAppointmentsByDoctorId(doctorId: UUID): Flow<List<Appointment>> {
        return flowOf(fakeAppointments.filter { it.doctorId == doctorId })
    }
}
