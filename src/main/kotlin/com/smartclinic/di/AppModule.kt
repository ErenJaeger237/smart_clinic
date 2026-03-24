package com.smartclinic.di

import com.smartclinic.data.repository.FakeAppointmentRepositoryImpl
import com.smartclinic.data.repository.FakeDoctorRepositoryImpl
import com.smartclinic.data.repository.FakePatientRepositoryImpl
import com.smartclinic.domain.repository.AppointmentRepository
import com.smartclinic.domain.repository.DoctorRepository
import com.smartclinic.domain.repository.PatientRepository
import com.smartclinic.domain.usecase.*
import com.smartclinic.presentation.viewmodel.DashboardViewModel
import com.smartclinic.presentation.viewmodel.PatientViewModel
import org.koin.dsl.module

val appModule = module {
    // --- FAKE REPOSITORIES (DATABASE IS TEMPORARILY DISABLED) ---
    single<PatientRepository> { FakePatientRepositoryImpl() }
    single<DoctorRepository> { FakeDoctorRepositoryImpl() }
    single<AppointmentRepository> { FakeAppointmentRepositoryImpl() }

    // Use Cases
    single { GetPatientsUseCase(get()) }
    single { AddPatientUseCase(get()) }
    single { GetDoctorsUseCase(get()) }
    single { GetAppointmentsUseCase(get()) }
    single { ScheduleAppointmentUseCase(get()) }

    // ViewModels
    single { DashboardViewModel(get(), get(), get()) }
    single { PatientViewModel(get(), get()) }
}
