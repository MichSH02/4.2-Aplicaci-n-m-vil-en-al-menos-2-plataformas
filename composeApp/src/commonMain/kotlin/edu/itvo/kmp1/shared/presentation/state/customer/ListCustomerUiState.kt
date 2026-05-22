package edu.itvo.kmp1.shared.presentation.state.customer

import edu.itvo.kmp1.shared.domain.model.Customer

data class ListCustomerUiState(
    val customers: List<Customer> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null // Para capturar errores de carga o base de datos
)