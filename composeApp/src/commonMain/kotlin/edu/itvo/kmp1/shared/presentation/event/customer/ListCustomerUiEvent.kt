package edu.itvo.kmp1.shared.presentation.event.customer

sealed interface ListCustomerUiEvent {
    data object LoadCustomers : ListCustomerUiEvent
}