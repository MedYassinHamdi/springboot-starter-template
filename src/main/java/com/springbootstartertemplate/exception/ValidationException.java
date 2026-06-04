package com.springbootstartertemplate.exception;

public class ValidationException extends AppException {

    private static final long serialVersionUID = 1L;

    public ValidationException(String code, String message) {
        super(code, message);
    }
}
