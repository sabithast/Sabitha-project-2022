package com.example.student_info_portal.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

public class ErrorResponse {
    private String errorCode;
    private String errorMessage;

    // Parameterized Constructor (replacement for @AllArgsConstructor)
    public ErrorResponse(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    // Default Constructor (optional, but useful for frameworks like Jackson)
    public ErrorResponse(String message) {
    }

    // Getters
    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    // Setters
    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    // toString method (optional)
    @Override
    public String toString() {
        return "ErrorResponse{" +
                "errorCode='" + errorCode + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                '}';
    }


}
