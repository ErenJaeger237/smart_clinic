package com.smartclinic.domain.model

import java.util.UUID

enum class Gender {
    MALE, FEMALE, OTHER
}

data class Patient(
    val id: UUID = UUID.randomUUID(),
    val name: String,
    val age: Int,
    val gender: Gender,
    val contact: String,
    val medicalHistory: String? = null
)
