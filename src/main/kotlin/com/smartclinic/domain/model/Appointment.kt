package com.smartclinic.domain.model

import java.time.LocalDateTime
import java.util.UUID

enum class AppointmentStatus {
    SCHEDULED, COMPLETED, CANCELLED
}

data class Appointment(
    val id: UUID = UUID.randomUUID(),
    val patientId: UUID,
    val doctorId: UUID,
    val dateTime: LocalDateTime,
    val status: AppointmentStatus = AppointmentStatus.SCHEDULED
)
