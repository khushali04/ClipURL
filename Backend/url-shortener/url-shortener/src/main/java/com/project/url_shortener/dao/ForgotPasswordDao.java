package com.project.url_shortener.dao;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ForgotPasswordDao {

    @NotBlank(message = "Email is required")
    private String email;
}
