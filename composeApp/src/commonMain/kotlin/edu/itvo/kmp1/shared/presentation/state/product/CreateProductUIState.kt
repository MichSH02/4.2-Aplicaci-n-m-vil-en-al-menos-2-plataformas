package edu.itvo.kmp1.shared.presentation.state.product

data class CreateProductUIState(
    val code: String = "",
    val description: String = "",
    val category: String = "",
    val price: String = "",
    val stock: String = "",
    val taxable: Boolean = true,
    val isLoading: Boolean = false,
    val errorMessage: String? = null, // Para mostrar errores de validación (ej: "Stock inválido")
    val isSuccess: Boolean = false    // Para saber cuándo cerrar la pantalla tras guardar
)