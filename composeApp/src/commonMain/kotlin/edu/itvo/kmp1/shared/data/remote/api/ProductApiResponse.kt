package edu.itvo.kmp1.shared.data.remote.api

import edu.itvo.kmp1.shared.data.remote.dto.ProductDto

interface ProductApiService {
    @GET("products")
    suspend fun getProducts(): ApiResponse<List<ProductDto>>
    @GET("products/{code}")
    suspend fun findProductByCode(
        @Path("code") code: String
    ): ProductDto
    @POST("products")
    suspend fun saveProduct(
        @Body product: ProductDto
    ): ApiResponse<ProductDto>
    @PUT("products/{code}")
    suspend fun updateProduct(
        @Path("code") code: String,
        @Body product: ProductDto
    ): ApiResponse<ProductDto>
    @DELETE("products/{code}")
    suspend fun deleteProduct(
        @Path("code") code: String
    )
}