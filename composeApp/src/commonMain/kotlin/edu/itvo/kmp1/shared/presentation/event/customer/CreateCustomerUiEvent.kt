package edu.itvo.kmp1.shared.presentation.event.customer

sealed interface CreateCustomerUiEvent {
    data class CodeChanged(val value: String) : CreateCustomerUiEvent
    data class NameChanged(val value: String) : CreateCustomerUiEvent
    data class PhoneChanged(val value: String) : CreateCustomerUiEvent
    data class EmailChanged(val value: String) : CreateCustomerUiEvent
    data class AddressChanged(val value: String) : CreateCustomerUiEvent

    // Usamos data object para una mejor representación en logs/debugging
    data object SaveClicked : CreateCustomerUiEvent
}