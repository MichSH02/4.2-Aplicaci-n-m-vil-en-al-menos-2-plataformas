package edu.itvo.kmp1.shared.domain.usecase.validation

import edu.itvo.kmp1.shared.domain.model.Customer

class CustomerValidator {
    private val emailRegex = Regex(
        "[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}" +
                "\\@" +
                "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}" +
                "(" +
                "\\." +
                "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25}" +
                ")+"
    )
    operator fun invoke(customer: Customer): ValidationResult =
        listOfNotNull(
            "Code required".takeIf { customer.code.isBlank() },
            "Name required".takeIf { customer.name.isBlank() },
            "Phone required".takeIf { customer.phone.isBlank() },
            "Email required".takeIf { customer.email.isBlank() },
            "Address required".takeIf { customer.address.isBlank() },
            "Invalid email format".takeIf {
                customer.email.isNotBlank() && !emailRegex.matches(customer.email)
            }
        ).firstOrNull()
            ?.let { ValidationResult.Error(it) }
            ?: ValidationResult.Success
}