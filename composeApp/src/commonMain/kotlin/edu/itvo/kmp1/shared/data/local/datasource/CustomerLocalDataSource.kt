package edu.itvo.kmp1.shared.data.local.datasource

import kotlinx.coroutines.flow.Flow

class CustomerLocalDataSource @Inject constructor(
    private val dao: CustomerDao
) {
    fun getCustomers(): Flow<List<CustomerEntity>> {
        return dao.getCustomers()
    }
    suspend fun findCustomerByCode(code: String): CustomerEntity? {
        return dao.findByCode(code)
    }
    suspend fun saveCustomer(customer: CustomerEntity) {
        dao.insert(customer)
    }
    suspend fun deleteCustomer(code: String) {
        dao.deleteByCode(code)
    }
}