package edu.itvo.kmp1.shared.presentation.viewmodel.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.itvo.kmp1.shared.domain.model.Customer
import edu.itvo.kmp1.shared.domain.usecase.customer.DeleteCustomerUseCase
import edu.itvo.kmp1.shared.domain.usecase.customer.GetCustomersUseCase
import edu.itvo.kmp1.shared.presentation.effect.customer.ListCustomerUiEffect
import edu.itvo.kmp1.shared.presentation.state.customer.ListCustomerUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ListCustomerViewModel(
    private val getCustomersUseCase: GetCustomersUseCase,
    private val deleteCustomerUseCase: DeleteCustomerUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ListCustomerUiState())
    // Usamos asStateFlow() para que la UI no pueda modificar el estado directamente
    val state: StateFlow<ListCustomerUiState> = _state.asStateFlow()

    private val _effect = Channel<ListCustomerUiEffect>()
    val effect = _effect.receiveAsFlow()

    init {
        loadCustomers()
    }

    private fun loadCustomers() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                // Como getCustomers() devuelve un Flow, usamos collect
                getCustomersUseCase().collect { customers ->
                    _state.update {
                        it.copy(
                            customers = customers,
                            isLoading = false,
                            error = null
                        )
                    }
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Error al cargar clientes"
                    )
                }
                _effect.send(
                    ListCustomerUiEffect.ShowError(
                        e.message ?: "Error al cargar clientes"
                    )
                )
            }
        }
    }

    fun onDeleteCustomer(customer: Customer) {
        viewModelScope.launch {
            try {
                deleteCustomerUseCase(customer)
            } catch (e: Exception) {
                _effect.send(
                    ListCustomerUiEffect.ShowError(
                        e.message ?: "No se pudo eliminar el cliente"
                    )
                )
            }
        }
    }
}