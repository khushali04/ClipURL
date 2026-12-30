package com.project.url_shortener.dao;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserDao {

    private Integer id;

    @NotBlank(message = "First name is required")
    @Size(max = 255, message = "First name is too long")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 255, message = "Last name is too long")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    @Size(max = 255, message = "Email is too long")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 72, message = "Password must be 6 to 72 characters")
    private String password;

}
