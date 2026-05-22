package edu.itvo.kmp1.shared.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Customer(
    val code: String = "",
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val address: String = ""
)