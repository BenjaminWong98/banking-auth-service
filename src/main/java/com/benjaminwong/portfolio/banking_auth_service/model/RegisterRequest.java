package com.benjaminwong.portfolio.banking_auth_service.model;

public record RegisterRequest(
        @jakarta.validation.constraints.NotBlank String username,
        @jakarta.validation.constraints.NotBlank String password,
        @jakarta.validation.constraints.NotBlank @jakarta.validation.constraints.Email String email
) {
}
