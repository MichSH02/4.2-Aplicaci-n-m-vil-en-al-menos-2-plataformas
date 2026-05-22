package edu.itvo.kmp1.shared.data.local.entity

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey
    val code: String,
    val description: String,
    val category: String,
    val price: Double,
    val stock: Int,
    val taxable: Boolean
)
