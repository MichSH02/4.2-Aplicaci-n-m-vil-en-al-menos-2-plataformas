package edu.itvo.kmp1.shared.data.local.entity

data class CustomerEntity(
    @PrimaryKey
    val code: String,
    val name: String,
    val phone: String,
    val email: String,
    val address: String
)