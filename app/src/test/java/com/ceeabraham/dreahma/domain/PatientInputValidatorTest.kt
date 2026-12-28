package com.ceeabraham.dreahma.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PatientInputValidatorTest {
    @Test
    fun blankNameIsRejected() {
        assertEquals("Name is required", PatientInputValidator.validateName(" "))
    }

    @Test
    fun validNameIsAccepted() {
        assertNull(PatientInputValidator.validateName("Patient One"))
    }

    @Test
    fun invalidContactIsRejected() {
        assertEquals("Contact number is invalid", PatientInputValidator.validateContact("123"))
    }

    @Test
    fun validContactIsAccepted() {
        assertNull(PatientInputValidator.validateContact("+91 98765 43210"))
    }
}
