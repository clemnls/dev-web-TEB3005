package com.spring.henallux.app.model;

import jakarta.validation.constraints.*;

/**
 * The registration form submitted by a new client extends {@link AccountForm}.
 * Contains email and password fields.
 * Uses Jakarta Bean Validation annotations to validate user input.
 */
public class RegisterForm extends AccountForm{
    @NotBlank(message = "{register.email.required}")
    @Email(message = "{register.email.invalid}")
    @Size(max = 255, message = "{register.size.max}")
    private String email;

    @NotBlank(message = "{register.password.required}")
    @Size(min = 8, max = 128, message = "{register.password.size}")
    private String password;

    @NotBlank(message = "{register.confirm.required}")
    private String confirmPassword;


    @AssertTrue(message = "{register.password.mismatch}")
    public boolean isPasswordConfirmed() {
        if (password == null || password.isBlank() || confirmPassword == null || confirmPassword.isBlank()) {
            return true;
        }
        return password.equals(confirmPassword);
    }

    public RegisterForm(){}

    public RegisterForm(String firstname, String lastname, String phone,
                        String streetName, Integer streetNumber, String boxNumber,
                        String postalCode, String city, String country,
                        String email, String password, String confirmPassword) {
        super(firstname, lastname, phone, streetName, streetNumber, boxNumber, postalCode, city, country);
        this.email = email;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}