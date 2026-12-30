package com.project.url_shortener.dao;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ResetPasswordDao {

    @NotBlank(message = "Token is required")
    private String token;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 72, message = "Password must be 6 to 72 characters")
    private String newPassword;
}
