package edu.itvo.kmp1.shared.data.remote.dto

data class CustomerDto(
    @SerializedName("id")
    val code: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("phone")
    val phone: String,
    @SerializedName("address")
    val address: String
)