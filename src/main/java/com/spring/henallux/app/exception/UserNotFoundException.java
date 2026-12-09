package com.spring.henallux.app.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String user) {
        super("user not found: " + user);
    }
}