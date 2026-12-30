package com.project.url_shortener.dao;

import lombok.Data;

import java.util.Date;

@Data
public class ErrorResponse {
    private String message;
    private String error;
    private Date timestamp;

    public ErrorResponse(String message, String error, Date date) {
        this.message = message;
        this.error = error;
        this.timestamp = date;
    }
}
