package com.benjaminwong.portfolio.banking_auth_service.constant;

import com.benjaminwong.portfolio.common.core.error.ErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AuthErrorCode implements ErrorCode {

    INVALID_CREDENTIALS("B-1001", "Invalid username or password"),
    ACCOUNT_LOCKED("B-1002", "Account is temporarily locked"),
    USER_NOT_FOUND("B-1003", "User does not exist");

    private final String code;
    private final String message;

    @Override public String code() { return this.code; }
    @Override public String message() { return this.message; }
}