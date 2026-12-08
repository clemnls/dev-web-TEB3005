package com.spring.henallux.app.model;

import jakarta.validation.constraints.*;

/**
 * The registration form submitted by a new client.
 * Uses Jakarta Bean Validation annotations to validate user input.
 */
public class RegisterForm {
    @NotBlank(message = "{register.email.required}")
    @Email(message = "{register.email.invalid}")
    @Size(max = 255, message = "{register.size.max}")
    private String email;

    @NotBlank(message = "{register.password.required}")
    @Size(min = 8, max = 128, message = "{register.password.size}")
    private String password;

    @NotBlank(message = "{register.confirm.required}")
    private String confirmPassword;

    @NotBlank(message = "{register.firstname.required}")
    @Size(max = 100, message = "{register.size.max}")
    private String firstname;

    @NotBlank(message = "{register.lastname.required}")
    @Size(max = 100, message = "{register.size.max}")
    private String lastname;

    @NotBlank(message = "{register.phone.required}")
    @Pattern(regexp = "^\\+?[0-9\\s-]{8,15}$", message = "{register.phone.invalid}")
    private String phone;

    @NotBlank(message = "{register.street.required}")
    @Size(max = 255, message = "{register.size.max}")
    private String streetName;

    @NotNull(message = "{register.streetNumber.required}")
    @Positive(message = "{register.streetNumber.positive}")
    private Integer streetNumber;

    @Size(max = 10, message = "{register.size.max}")
    private String boxNumber;

    @NotBlank(message = "{register.postalCode.required}")
    @Size(min = 4, max = 10, message = "{register.postalCode.size}")
    @Pattern(regexp = "^[0-9A-Za-z\\s-]*$", message = "{register.postalCode.invalid}")
    private String postalCode;

    @NotBlank(message = "{register.city.required}")
    @Size(max = 128, message = "{register.size.max}")
    private String city;

    @NotBlank(message = "{register.country.required}")
    @Size(max = 100, message = "{register.size.max}")
    private String country;

    @AssertTrue(message = "{register.password.mismatch}")
    public boolean isPasswordConfirmed() {
        if (password == null || confirmPassword == null) {
            return false;
        }
        return password.equals(confirmPassword);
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

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public Integer getStreetNumber() {
        return streetNumber;
    }

    public void setStreetNumber(Integer streetNumber) {
        this.streetNumber = streetNumber;
    }

    public String getBoxNumber() {
        return boxNumber;
    }

    public void setBoxNumber(String boxNumber) {
        this.boxNumber = boxNumber;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}