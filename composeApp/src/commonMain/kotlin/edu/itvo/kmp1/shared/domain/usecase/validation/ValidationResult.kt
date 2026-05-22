package edu.itvo.kmp1.shared.domain.usecase.validation

sealed class ValidationResult {
    data object Success : ValidationResult()
    data class Error(val message: String) : ValidationResult()
}