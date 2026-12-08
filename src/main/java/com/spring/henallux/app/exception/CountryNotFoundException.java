package com.spring.henallux.app.exception;

public class CountryNotFoundException extends RuntimeException {
    public CountryNotFoundException(String country) {
        super("Unknown country: " + country);
    }
}