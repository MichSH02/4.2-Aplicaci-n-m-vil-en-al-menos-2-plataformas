package edu.itvo.kmp1.shared.presentation.viewmodel.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.itvo.kmp1.shared.domain.model.Product
import edu.itvo.kmp1.shared.domain.usecase.product.CreateProductUseCase
import edu.itvo.kmp1.shared.domain.usecase.validation.ProductValidator
import edu.itvo.kmp1.shared.domain.usecase.validation.ValidationResult
import edu.itvo.kmp1.shared.presentation.effect.product.CreateProductUIEffect
import edu.itvo.kmp1.shared.presentation.event.product.CreateProductUIEvent
import edu.itvo.kmp1.shared.presentation.state.product.CreateProductUIState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateProductViewModel(
    private val createProductUseCase: CreateProductUseCase,
    private val productValidator: ProductValidator // Agregamos el validador
) : ViewModel() {

    private val _state = MutableStateFlow(CreateProductUIState())
    val state: StateFlow<CreateProductUIState> = _state.asStateFlow()

    private val _effect = Channel<CreateProductUIEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: CreateProductUIEvent) {
        when (event) {
            is CreateProductUIEvent.CodeChanged -> updateState { copy(code = event.value, errorMessage = null) }
            is CreateProductUIEvent.DescriptionChanged -> updateState { copy(description = event.value, errorMessage = null) }
            is CreateProductUIEvent.CategoryChanged -> updateState { copy(category = event.value, errorMessage = null) }
            is CreateProductUIEvent.PriceChanged -> updateState { copy(price = event.value, errorMessage = null) }
            is CreateProductUIEvent.StockChanged -> updateState { copy(stock = event.value, errorMessage = null) }
            is CreateProductUIEvent.TaxableChanged -> updateState { copy(taxable = event.value) }
            CreateProductUIEvent.SaveClicked -> saveProduct()
        }
    }

    private fun saveProduct() {
        val currentState = _state.value

        // Convertimos los valores de la UI a valores numéricos
        val price = currentState.price.toDoubleOrNull() ?: -1.0
        val stock = currentState.stock.toIntOrNull() ?: -1

        val productToValidate = Product(
            code = currentState.code,
            description = currentState.description,
            category = currentState.category,
            price = price,
            stock = stock,
            taxable = currentState.taxable
        )

        // 1. Validación usando el componente de dominio
        when (val validationResult = productValidator(productToValidate)) {
            is ValidationResult.Error -> {
                updateState { copy(errorMessage = validationResult.message) }
                sendEffect(CreateProductUIEffect.ShowError(validationResult.message))
                return
            }
            ValidationResult.Success -> { /* Continua */ }
        }

        // 2. Proceso de guardado
        viewModelScope.launch {
            updateState { copy(isLoading = true) }
            try {
                createProductUseCase(productToValidate)
                sendEffect(CreateProductUIEffect.ShowSuccess("Producto creado con éxito"))
                sendEffect(CreateProductUIEffect.NavigateBack) // Cerramos pantalla
            } catch (e: Exception) {
                sendEffect(CreateProductUIEffect.ShowError(e.message ?: "Error al guardar"))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun updateState(update: CreateProductUIState.() -> CreateProductUIState) {
        _state.update(update)
    }

    private fun sendEffect(effect: CreateProductUIEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}