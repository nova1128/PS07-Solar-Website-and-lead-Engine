package com.solar.leadengine.leads;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LeadRequestValidationTest {
    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void createValidator() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void closeValidatorFactory() {
        factory.close();
    }

    @Test
    void acceptsValidLeadRequest() {
        assertTrue(validator.validate(validRequest()).isEmpty());
    }

    @Test
    void rejectsBlankNameAndInvalidEmail() {
        LeadRequest request = validRequest();
        request.setFullName(" ");
        request.setEmail("not-an-email");

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void rejectsInvalidPhone() {
        LeadRequest request = validRequest();
        request.setPhone("abc");

        assertFalse(validator.validate(request).isEmpty());
    }

    private LeadRequest validRequest() {
        LeadRequest request = new LeadRequest();
        request.setFullName("Riya Sharma");
        request.setEmail("riya@example.com");
        request.setPhone("9876543210");
        request.setEstimateId(42L);
        return request;
    }
}
