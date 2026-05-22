package edu.itvo.kmp1.shared.presentation.effect.product

sealed interface CreateProductUIEffect {
    object NavigateBack: CreateProductUIEffect
    data class ShowError(val message: String) : CreateProductUIEffect
    data class ShowSuccess(val message : String): CreateProductUIEffect
}