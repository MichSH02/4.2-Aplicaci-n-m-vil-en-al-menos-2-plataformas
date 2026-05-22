package edu.itvo.kmp1.shared.data.local.datasource

import kotlinx.coroutines.flow.Flow

class ProductLocalDataSource @Inject constructor(
    private val dao: ProductDao
) {
    fun getProducts(): Flow<List<ProductEntity>> {
        return dao.getProducts()
    }
    suspend fun findProductByCode(productCode: String): ProductEntity? {
        return dao.findByCode(productCode)
    }
    suspend fun saveProduct(product: ProductEntity) {
        dao.insert(product)
    }
    suspend fun deleteProduct(productCode: String) {
        dao.deleteByCode(productCode)
    }
    suspend fun replaceAll(products: List<ProductEntity>){
        dao.replaceAll(products)
    }
}