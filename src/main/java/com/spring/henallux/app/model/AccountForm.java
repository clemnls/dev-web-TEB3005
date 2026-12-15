package com.spring.henallux.app.model;

import jakarta.validation.constraints.*;

/**
 * The form used by a client to update this information.
 * Contains firstname, lastname, phone, email, adresse information.
 * Uses Jakarta Bean Validation annotations to validate user input.
 */
public class AccountForm {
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
    private String locality;

    @NotBlank(message = "{register.country.required}")
    @Size(max = 100, message = "{register.size.max}")
    private String country;

    public AccountForm() {}

    public AccountForm(String firstname, String lastname, String phone,
                       String streetName, Integer streetNumber, String boxNumber,
                       String postalCode, String city, String country) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.phone = phone;
        this.streetName = streetName;
        this.streetNumber = streetNumber;
        this.boxNumber = boxNumber;
        this.postalCode = postalCode;
        this.locality = city;
        this.country = country;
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

    public String getLocality() {
        return locality;
    }

    public void setLocality(String city) {
        this.locality = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}