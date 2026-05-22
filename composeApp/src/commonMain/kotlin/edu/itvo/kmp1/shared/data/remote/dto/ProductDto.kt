package edu.itvo.kmp1.shared.data.remote.dto

data class ProductDto (
    @SerializedName("code")
    val code: String,
    val description: String,
    val category: String,
    val price: Double,
    val stock: Int,
    val taxable: Boolean
)