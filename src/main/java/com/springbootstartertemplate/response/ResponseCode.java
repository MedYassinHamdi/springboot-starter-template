package com.springbootstartertemplate.response;

public enum ResponseCode {

    SUCCESS("APP-00000000", "success"),
    ERROR("APP-00000001", "Internal Error"),
    VALIDATION_DATA_ERROR("APP-00000002", "One or several parameters have wrong format"),
    VALIDATION_RESTRICTION_ERROR("APP-00000003", "The user does not have access to the resource");

    private final String code;
    private final String message;

    ResponseCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
