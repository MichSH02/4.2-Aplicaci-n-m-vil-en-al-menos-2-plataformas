package edu.itvo.kmp1.shared.data.remote.mapper

import edu.itvo.kmp1.shared.data.local.entity.ProductEntity
import edu.itvo.kmp1.shared.data.remote.dto.ProductDto
import edu.itvo.kmp1.shared.domain.model.Product

fun ProductDto.toDomain(): Product = Product(
    code, description, category, price, stock, taxable
)

fun ProductDto.toEntity(): ProductEntity = ProductEntity(
    code, description, category, price, stock, taxable
)

fun Product.toDto(): ProductDto = ProductDto(
    code, description, category, price, stock, taxable
)
