package com.benjaminwong.portfolio.banking_auth_service.model;

public record RegisterRequest(
        String username,
        String password,
        String email
) {
}
