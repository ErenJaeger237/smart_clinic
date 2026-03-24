package com.smartclinic.data.repository

import com.smartclinic.domain.model.Gender
import com.smartclinic.domain.model.Patient
import com.smartclinic.domain.repository.PatientRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.util.UUID

class FakePatientRepositoryImpl : PatientRepository {

    private val fakePatients = mutableListOf(
        Patient(
            id = UUID.fromString("a87b973e-3269-4564-9273-2e7dfd8b7a66"),
            name = "John Appleseed",
            age = 45,
            gender = Gender.MALE,
            contact = "555-0101",
            medicalHistory = "Seasonal allergies."
        ),
        Patient(
            id = UUID.fromString("b98c084a-432a-485a-8380-66c3c54d1a21"),
            name = "Jane Doe",
            age = 32,
            gender = Gender.FEMALE,
            contact = "555-0102",
            medicalHistory = "No significant history."
        )
    )

    override fun getAllPatients(): Flow<List<Patient>> {
        return flowOf(fakePatients)
    }

    override suspend fun getPatientById(id: UUID): Patient? {
        return fakePatients.find { it.id == id }
    }

    override suspend fun addPatient(patient: Patient) {
        fakePatients.add(patient)
    }

    override suspend fun updatePatient(patient: Patient) {
        val index = fakePatients.indexOfFirst { it.id == patient.id }
        if (index != -1) {
            fakePatients[index] = patient
        }
    }

    override suspend fun deletePatient(id: UUID) {
        fakePatients.removeAll { it.id == id }
    }
}
