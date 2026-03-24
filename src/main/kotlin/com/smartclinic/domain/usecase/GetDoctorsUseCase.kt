package com.smartclinic.domain.usecase

import com.smartclinic.domain.model.Doctor
import com.smartclinic.domain.repository.DoctorRepository
import kotlinx.coroutines.flow.Flow

class GetDoctorsUseCase(private val repository: DoctorRepository) {
    operator fun invoke(): Flow<List<Doctor>> = repository.getAllDoctors()
}
