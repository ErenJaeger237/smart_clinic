package com.smartclinic.domain.model

import java.util.UUID

data class Doctor(
    val id: UUID = UUID.randomUUID(),
    val name: String,
    val specialization: String,
    val contact: String
)
