package edu.itvo.kmp1.shared.presentation.viewmodel.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.itvo.kmp1.shared.domain.usecase.product.DeleteProductUseCase
import edu.itvo.kmp1.shared.domain.usecase.product.ListProductsUseCase
import edu.itvo.kmp1.shared.presentation.effect.product.ListProductUIEffect
import edu.itvo.kmp1.shared.presentation.state.product.ListProductUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ListProductViewModel(
    private val getProductsUseCase: ListProductsUseCase,
    private val deleteProductUseCase: DeleteProductUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ListProductUiState(isLoading = true))
    val uiState: StateFlow<ListProductUiState> = _uiState.asStateFlow()

    private val _effect = Channel<ListProductUIEffect>()
    val effect = _effect.receiveAsFlow()

    init {
        observeProducts()
    }
    private fun observeProducts() {
        getProductsUseCase()
            .onEach { products ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        products = products,
                        error = null
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    fun deleteProduct(productCode: String) {
        viewModelScope.launch {
            try {
                deleteProductUseCase(productCode)
            } catch (e: Exception) {
                _effect.send(
                    ListProductUIEffect.ShowError(
                        e.message ?: "No se pudo eliminar el producto"
                    )
                )
            }
        }
    }
}