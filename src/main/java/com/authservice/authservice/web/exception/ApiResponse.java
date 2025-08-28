package com.authservice.authservice.web.exception;

public class ApiResponse {
    private String message;
    private int status;

    public ApiResponse(String message, int status) {
        this.message = message;
        this.status = status;
    }

    // Getters y setters
}

