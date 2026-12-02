package com.benjaminwong.portfolio.banking_auth_service.service;

import com.benjaminwong.portfolio.banking_auth_service.model.RegisterRequest;
import com.benjaminwong.portfolio.entity.UserEntity;
import com.benjaminwong.portfolio.banking_auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public Mono<UserEntity> register(RegisterRequest request) {

        log.info("start register: {}", request.username());

        return repository.existsByUsername(request.username())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.error(new RuntimeException("USER_ALREADY_EXISTS"));
                    }

                    String hashed = encoder.encode(request.password());

                    var user = new UserEntity(null, request.username(), hashed, request.email());

                    return repository.save(user);
                });
    }

    public Mono<Boolean> validate(String username, String password) {

        return repository.findByUsername(username)
                .map(user -> encoder.matches(password, user.password()))
                .defaultIfEmpty(false);
    }
}