package edu.itvo.kmp1.shared.presentation.state.customer

data class CreateCustomerUiState(
    val code: String = "",
    val name: String = "",
    val phone: String = "",
    val email: String = "",
    val address: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null, // Para mostrar errores de validación
    val isSuccess: Boolean = false   // Para saber cuándo cerrar la pantalla
)