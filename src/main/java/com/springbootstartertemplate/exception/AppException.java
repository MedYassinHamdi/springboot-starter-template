package com.springbootstartertemplate.exception;

import com.springbootstartertemplate.response.ResponseCode;

public class AppException extends Exception {

    private static final long serialVersionUID = 1L;

    private final String responseCode;

    public AppException(Throwable cause) {
        super(cause);
        this.responseCode = null;
    }

    public AppException(String code, String message) {
        super(message);
        this.responseCode = code;
    }

    public AppException(String message) {
        super(message);
        this.responseCode = null;
    }

    public AppException(ResponseCode responseCode) {
        super(responseCode.getMessage());
        this.responseCode = responseCode.getCode();
    }

    public String getResponseCode() {
        return responseCode;
    }
}
