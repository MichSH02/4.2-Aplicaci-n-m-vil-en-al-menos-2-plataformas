package edu.itvo.kmp1.shared.presentation.state.product

import edu.itvo.kmp1.shared.domain.model.Product

data class ListProductUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null // Campo esencial para feedback al usuario
)