package com.project.url_shortener.dao;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDao {

    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;
}
