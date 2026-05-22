package edu.itvo.kmp1.shared.domain.usecase.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.itvo.kmp1.shared.domain.model.Customer
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ListCustomerViewModel (
    getCustomersUseCase: GetCustomersUseCase,
    private val deleteCustomerUseCase: DeleteCustomerUseCase
) : ViewModel() {
    val customers = getCustomersUseCase()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
    fun deleteCustomer(customer: Customer) {
        viewModelScope.launch {
            deleteCustomerUseCase(customer)
        }
    }
}