package com.project.url_shortener.dao;

import lombok.Data;

@Data
public class ResetPasswordDao {
    private String token;
    private String newPassword;
}
