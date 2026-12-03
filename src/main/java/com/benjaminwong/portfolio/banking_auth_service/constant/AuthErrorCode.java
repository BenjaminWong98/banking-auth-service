package com.benjaminwong.portfolio.banking_auth_service.constant;

import com.benjaminwong.portfolio.common.core.error.ErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AuthErrorCode implements ErrorCode {

    INVALID_CREDENTIALS("B-1001", "Invalid username or password", 401),
    ACCOUNT_LOCKED("B-1002", "Account is temporarily locked", 403),
    USER_NOT_FOUND("B-1003", "User does not exist", 404),
    USER_ALREADY_EXISTS("B-1004", "Username already exists", 409);

    private final String code;
    private final String message;
    private final int httpStatus;

    @Override public String code() { return this.code; }
    @Override public String message() { return this.message; }
    @Override public int httpStatus() { return this.httpStatus; }
}
