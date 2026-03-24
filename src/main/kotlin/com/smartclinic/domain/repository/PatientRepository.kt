package com.smartclinic.domain.repository

import com.smartclinic.domain.model.Patient
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface PatientRepository {
    fun getAllPatients(): Flow<List<Patient>>
    suspend fun getPatientById(id: UUID): Patient?
    suspend fun addPatient(patient: Patient)
    suspend fun updatePatient(patient: Patient)
    suspend fun deletePatient(id: UUID)
}
