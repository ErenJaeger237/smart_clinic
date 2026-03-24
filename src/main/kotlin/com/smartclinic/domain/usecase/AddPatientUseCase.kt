package com.smartclinic.domain.usecase

import com.smartclinic.domain.model.Patient
import com.smartclinic.domain.repository.PatientRepository

class AddPatientUseCase(private val repository: PatientRepository) {
    suspend operator fun invoke(patient: Patient) = repository.addPatient(patient)
}
