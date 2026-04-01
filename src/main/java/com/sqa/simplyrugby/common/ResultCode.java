package com.sqa.simplyrugby.common;

public enum ResultCode {

    SUCCESS(200, "Operation successful"),
    FAILED(500, "Operation failed"),

    USER_HAS_EXISTED(1001, "Email already exists"),
    USER_REGISTER_ERROR(1002, "Registration failed"),
    USER_NOT_EXIST(1003, "User does not exist"),
    USER_PASSWORD_ERROR(1004, "Incorrect password"),
    USER_ACCOUNT_FORBIDDEN(1005, "Account disabled"),
    USER_EMAIL_NOT_EXIST(1006, "Email is not registered"),
    USER_RESET_PASSWORD_ERROR(1007, "Reset password failed"),
    INVITE_CODE_ERROR(1008, "Invalid invitation code"),
    PARAM_ERROR(1009, "Missing or invalid parameters"),
    UNAUTHORIZED(1010, "Unauthorized");

    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}