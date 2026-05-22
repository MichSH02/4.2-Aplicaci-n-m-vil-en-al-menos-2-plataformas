package edu.itvo.kmp1.shared.presentation.effect.customer

sealed interface CreateCustomerUiEffect {
    data class ShowSuccess(val message: String) : CreateCustomerUiEffect
    data class ShowError(val message: String) : CreateCustomerUiEffect
    data object NavigateBack : CreateCustomerUiEffect
}