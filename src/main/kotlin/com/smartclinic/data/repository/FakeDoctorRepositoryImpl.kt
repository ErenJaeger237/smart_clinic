package com.smartclinic.data.repository

import com.smartclinic.domain.model.Doctor
import com.smartclinic.domain.repository.DoctorRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.util.UUID

class FakeDoctorRepositoryImpl : DoctorRepository {

    private val fakeDoctors = mutableListOf(
        Doctor(
            id = UUID.fromString("c1d8a33a-3e3e-4e5a-b3b0-6a2d6e8a7b3c"),
            name = "Dr. Emily Carter",
            specialization = "Cardiology",
            contact = "555-0201"
        ),
        Doctor(
            id = UUID.fromString("d2e9b44b-4f4f-5f6b-c4c1-7b3e7f9b8c4d"),
            name = "Dr. Ben Adams",
            specialization = "Pediatrics",
            contact = "555-0202"
        )
    )

    override fun getAllDoctors(): Flow<List<Doctor>> {
        return flowOf(fakeDoctors)
    }

    override suspend fun getDoctorById(id: UUID): Doctor? {
        return fakeDoctors.find { it.id == id }
    }

    override suspend fun addDoctor(doctor: Doctor) {
        fakeDoctors.add(doctor)
    }

    override suspend fun updateDoctor(doctor: Doctor) {
        val index = fakeDoctors.indexOfFirst { it.id == doctor.id }
        if (index != -1) {
            fakeDoctors[index] = doctor
        }
    }

    override suspend fun deleteDoctor(id: UUID) {
        fakeDoctors.removeAll { it.id == id }
    }
}
