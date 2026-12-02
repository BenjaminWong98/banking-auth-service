package com.benjaminwong.portfolio.banking_auth_service.service;

import com.benjaminwong.portfolio.banking_auth_service.constant.AuthErrorCode;
import com.benjaminwong.portfolio.common.core.base.ServiceId;
import com.benjaminwong.portfolio.common.core.error.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;
    private final JwtService jwtService;

    public Mono<String> authenticate(String username, String password) {
        return userService.validate(username, password)
                .flatMap(valid -> {
                    if (!valid) {
                        return Mono.error(new DomainException(ServiceId.AUTH_SERVICE, AuthErrorCode.INVALID_CREDENTIALS));
                    }
                    return Mono.just(jwtService.generate(username));
                });
    }
}