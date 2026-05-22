package edu.itvo.kmp1.shared.data.remote.api

data class ApiResponse <T>(
    val success: Boolean,
    val data: T
)