package edu.itvo.kmp1.shared.domain.usecase.product

import edu.itvo.kmp1.shared.domain.model.Product
import edu.itvo.kmp1.shared.domain.repository.ProductRepository

class CreateProductUseCase (
    private val repository: ProductRepository
) {
    suspend operator fun invoke(product: Product) {
        val existing = repository.findProductByCode(product.code)
        require(existing == null) {
            "Product with code ${product.code} already exists"
        }
        repository.saveProduct(product)
    }
}