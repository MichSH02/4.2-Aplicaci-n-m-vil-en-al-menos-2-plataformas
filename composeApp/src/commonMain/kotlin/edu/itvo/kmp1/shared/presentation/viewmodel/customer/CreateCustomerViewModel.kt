package edu.itvo.kmp1.shared.presentation.viewmodel.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.itvo.kmp1.shared.domain.model.Customer
import edu.itvo.kmp1.shared.domain.usecase.customer.CreateCustomerUseCase
import edu.itvo.kmp1.shared.domain.usecase.validation.CustomerValidator
import edu.itvo.kmp1.shared.domain.usecase.validation.ValidationResult
import edu.itvo.kmp1.shared.presentation.effect.customer.CreateCustomerUiEffect
import edu.itvo.kmp1.shared.presentation.event.customer.CreateCustomerUiEvent
import edu.itvo.kmp1.shared.presentation.state.customer.CreateCustomerUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateCustomerViewModel(
    private val createCustomerUseCase: CreateCustomerUseCase,
    private val customerValidator: CustomerValidator // Inyectamos el validador que creamos
) : ViewModel() {

    private val _state = MutableStateFlow(CreateCustomerUiState())
    val state: StateFlow<CreateCustomerUiState> = _state.asStateFlow()

    private val _effect = Channel<CreateCustomerUiEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: CreateCustomerUiEvent) {
        when (event) {
            is CreateCustomerUiEvent.CodeChanged -> updateState { copy(code = event.value, errorMessage = null) }
            is CreateCustomerUiEvent.NameChanged -> updateState { copy(name = event.value, errorMessage = null) }
            is CreateCustomerUiEvent.PhoneChanged -> updateState { copy(phone = event.value, errorMessage = null) }
            is CreateCustomerUiEvent.EmailChanged -> updateState { copy(email = event.value, errorMessage = null) }
            is CreateCustomerUiEvent.AddressChanged -> updateState { copy(address = event.value, errorMessage = null) }
            CreateCustomerUiEvent.SaveClicked -> saveCustomer()
        }
    }

    private fun saveCustomer() {
        val currentState = _state.value

        // Creamos el objeto temporal para validar
        val customerToValidate = Customer(
            code = currentState.code,
            name = currentState.name,
            phone = currentState.phone,
            email = currentState.email,
            address = currentState.address
        )

        // 1. Usamos el validador multiplataforma
        when (val validationResult = customerValidator(customerToValidate)) {
            is ValidationResult.Error -> {
                updateState { copy(errorMessage = validationResult.message) }
                sendEffect(CreateCustomerUiEffect.ShowError(validationResult.message))
                return
            }
            ValidationResult.Success -> { /* Continuar */ }
        }

        // 2. Proceso de guardado
        viewModelScope.launch {
            updateState { copy(isLoading = true) }
            try {
                createCustomerUseCase(customerToValidate)
                sendEffect(CreateCustomerUiEffect.ShowSuccess("Cliente registrado con éxito"))
                sendEffect(CreateCustomerUiEffect.NavigateBack)
            } catch (e: Exception) {
                sendEffect(CreateCustomerUiEffect.ShowError(e.message ?: "Error al guardar"))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun updateState(update: CreateCustomerUiState.() -> CreateCustomerUiState) {
        _state.update(update)
    }

    private fun sendEffect(effect: CreateCustomerUiEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}