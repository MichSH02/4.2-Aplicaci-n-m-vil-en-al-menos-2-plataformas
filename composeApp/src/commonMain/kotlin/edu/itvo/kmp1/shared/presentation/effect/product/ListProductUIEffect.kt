package edu.itvo.kmp1.shared.presentation.effect.product

sealed interface ListProductUIEffect {
    data class ShowError(val message: String) : ListProductUIEffect
    data class ShowSuccess(val message: String) : ListProductUIEffect
    data class NavigateToDetail(val productCode: String) : ListProductUIEffect
}