package com.example.subscription.domain;

public class EnrollmentException extends RuntimeException {
    private final String code;

    public EnrollmentException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() { return code; }
}