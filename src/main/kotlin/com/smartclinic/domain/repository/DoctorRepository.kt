package com.smartclinic.domain.repository

import com.smartclinic.domain.model.Doctor
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface DoctorRepository {
    fun getAllDoctors(): Flow<List<Doctor>>
    suspend fun getDoctorById(id: UUID): Doctor?
    suspend fun addDoctor(doctor: Doctor)
    suspend fun updateDoctor(doctor: Doctor)
    suspend fun deleteDoctor(id: UUID)
}
