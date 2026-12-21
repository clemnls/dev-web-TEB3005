package com.spring.henallux.app.model;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegisterFormTest {

    private Validator validator;
    private RegisterForm form;

    @BeforeEach
    void setUp() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();

        form = new RegisterForm();
        form.setEmail("jean@test.be");
        form.setPassword("password123");
        form.setConfirmPassword("password123");
        form.setFirstname("Jean");
        form.setLastname("Dupont");
        form.setPhone("0470123456");
        form.setStreetName("Rue de Fer");
        form.setStreetNumber(12);
        form.setPostalCode("5000");
        form.setLocality("Namur");
        form.setCountry("Belgique");
    }

    @Test
    void validForm() {
        var violations = validator.validate(form);

        assertTrue(violations.isEmpty());
    }

    @Test
    void invalidEmail() {
        form.setEmail("jean");

        var violations = validator.validate(form);

        assertFalse(violations.isEmpty());
    }

    @Test
    void emptyFirstname() {
        form.setFirstname("");

        var violations = validator.validate(form);

        assertFalse(violations.isEmpty());
    }

    @Test
    void emptyLastname() {
        form.setLastname("");

        var violations = validator.validate(form);

        assertFalse(violations.isEmpty());
    }

    @Test
    void invalidPhone() {
        form.setPhone("abcdef");

        var violations = validator.validate(form);

        assertFalse(violations.isEmpty());
    }

    @Test
    void invalidPostalCode() {
        form.setPostalCode("12");

        var violations = validator.validate(form);

        assertFalse(violations.isEmpty());
    }

    @Test
    void invalidStreetNumber() {
        form.setStreetNumber(-1);

        var violations = validator.validate(form);

        assertFalse(violations.isEmpty());
    }

    @Test
    void passwordTooShort() {
        form.setPassword("123");

        var violations = validator.validate(form);

        assertFalse(violations.isEmpty());
    }

    @Test
    void passwordsDoNotMatch() {
        form.setConfirmPassword("differentPassword");

        var violations = validator.validate(form);

        assertFalse(violations.isEmpty());
    }
}
