package com.benjaminwong.portfolio.banking_auth_service.controller;

import com.benjaminwong.portfolio.banking_auth_service.model.LoginRequest;
import com.benjaminwong.portfolio.banking_auth_service.model.LoginResponse;
import com.benjaminwong.portfolio.banking_auth_service.model.RegisterRequest;
import com.benjaminwong.portfolio.banking_auth_service.model.RegisterResponse;
import com.benjaminwong.portfolio.banking_auth_service.service.AuthService;
import com.benjaminwong.portfolio.banking_auth_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import jakarta.validation.Valid;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("register")
    public Mono<RegisterResponse> register(@Valid @RequestBody RegisterRequest request) {

        return userService.register(request).map(user -> new RegisterResponse("USER_REGISTERED_SUCCESSFULLY"));
    }

    @PostMapping("login")
    public Mono<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

        return authService.authenticate(
                request.username(),
                request.password()
        ).map(token -> new LoginResponse(token, "Bearer"));
    }
}
