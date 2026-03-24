package com.smartclinic.domain.usecase

import com.smartclinic.domain.model.Patient
import com.smartclinic.domain.repository.PatientRepository
import kotlinx.coroutines.flow.Flow

class GetPatientsUseCase(private val repository: PatientRepository) {
    operator fun invoke(): Flow<List<Patient>> = repository.getAllPatients()
}
