package com.project.url_shortener.dao;

import lombok.Data;

@Data
public class UserDao {

    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;

}
