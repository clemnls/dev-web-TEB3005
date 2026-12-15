package com.spring.henallux.app.model;

import jakarta.validation.constraints.*;

public class PasswordForm {

    @NotBlank(message = "{password.current.required}")
    private String currentPassword;

    @NotBlank(message = "{register.password.required}")
    @Size(min = 8, max = 128, message = "{register.password.size}")
    private String newPassword;

    @NotBlank(message = "{register.confirm.required}")
    private String confirmPassword;

    @AssertTrue(message = "{register.password.mismatch}")
    public boolean isPasswordConfirmed() {
        if (newPassword == null || newPassword.isBlank() || confirmPassword == null || confirmPassword.isBlank()) {
            return true;
        }
        return newPassword.equals(confirmPassword);
    }

    public PasswordForm() {}

    public String getCurrentPassword() {
        return currentPassword;
    }

    public void setCurrentPassword(String currentPassword) {
        this.currentPassword = currentPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}