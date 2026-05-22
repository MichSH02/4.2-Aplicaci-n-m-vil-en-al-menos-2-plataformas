package edu.itvo.kmp1.shared.presentation.effect.customer

sealed interface ListCustomerUiEffect {
    data class ShowError(val message: String) : ListCustomerUiEffect
}