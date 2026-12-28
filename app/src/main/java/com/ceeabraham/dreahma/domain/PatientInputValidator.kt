package com.ceeabraham.dreahma.domain

object PatientInputValidator {
    fun validateName(name: String): String? {
        return if (name.isBlank()) "Name is required" else null
    }

    fun validateContact(number: String): String? {
        if (number.isBlank()) return null
        val digits = number.filter { it.isDigit() }
        return if (digits.length < 7 || digits.length > 15) {
            "Contact number is invalid"
        } else {
            null
        }
    }
}
