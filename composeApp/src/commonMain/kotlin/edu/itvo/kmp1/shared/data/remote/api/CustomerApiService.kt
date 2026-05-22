package edu.itvo.kmp1.shared.data.remote.api

import edu.itvo.kmp1.shared.data.remote.dto.CustomerDto

interface CustomerApiService {
    @GET("customers")
    suspend fun getCustomers(): List<CustomerDto>
    @GET("customers/{id}")
    suspend fun findCustomerById(
        @Path("id") id: String
    ): CustomerDto
    @POST("customers")
    suspend fun saveCustomer(
        @Body customer: CustomerDto
    ): CustomerDto
    @PUT("customers/{id}")
    suspend fun updateCustomer(
        @Path("id") id: String,
        @Body customer: CustomerDto
    ): CustomerDto
    @DELETE("customers/{id}")
    suspend fun deleteCustomer(
        @Path("id") id: String
    )
}