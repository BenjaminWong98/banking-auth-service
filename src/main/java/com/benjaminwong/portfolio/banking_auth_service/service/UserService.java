package com.benjaminwong.portfolio.banking_auth_service.service;

import com.benjaminwong.portfolio.banking_auth_service.model.RegisterRequest;
import com.benjaminwong.portfolio.banking_auth_service.constant.AuthErrorCode;
import com.benjaminwong.portfolio.common.core.base.ServiceId;
import com.benjaminwong.portfolio.entity.UserEntity;
import com.benjaminwong.portfolio.banking_auth_service.repository.UserRepository;
import com.benjaminwong.portfolio.common.core.error.DomainException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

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
                        return Mono.error(new DomainException(ServiceId.AUTH_SERVICE, AuthErrorCode.USER_ALREADY_EXISTS));
                    }

                    return Mono.fromCallable(() -> encoder.encode(request.password()))
                            .subscribeOn(Schedulers.boundedElastic())
                            .flatMap(hashed -> repository.save(new UserEntity(null, request.username(), hashed, request.email())));
                });
    }

    public Mono<Boolean> validate(String username, String password) {

        return repository.findByUsername(username)
                .filter(user -> user.password() != null)
                .flatMap(user -> Mono.fromCallable(() -> encoder.matches(password, user.password()))
                        .subscribeOn(Schedulers.boundedElastic()))
                .defaultIfEmpty(false);
    }
}
