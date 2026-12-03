package com.benjaminwong.portfolio.banking_auth_service;

import com.benjaminwong.portfolio.banking_auth_service.repository.UserRepository;
import com.benjaminwong.portfolio.entity.UserEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.Mockito.when;

@SpringBootTest(properties = "jwt.secret=integration-test-only-01234567890123456789")
class AuthResponseTest {
    @Autowired ApplicationContext context;
    @Autowired PasswordEncoder encoder;
    @MockitoBean UserRepository users;
    WebTestClient client;

    @BeforeEach void bind() { client = WebTestClient.bindToApplicationContext(context).build(); }

    @Test void loginReturnsWrappedSuccessAndInvalidCredentialsReturns401() {
        when(users.findByUsername("alice"))
                .thenReturn(Mono.just(new UserEntity(1L, "alice", encoder.encode("example"), "alice@example.org")));
        login("example").expectStatus().isOk().expectBody()
                .jsonPath("$.serviceId").isEqualTo("auth-service").jsonPath("$.code").isEqualTo("B-0000")
                .jsonPath("$.data.type").isEqualTo("Bearer").jsonPath("$.data.token").isNotEmpty();
        login("incorrect").expectStatus().isUnauthorized().expectBody()
                .jsonPath("$.serviceId").isEqualTo("auth-service").jsonPath("$.code").isEqualTo("B-1001");
    }

    @Test void validatesMissingPassword() {
        client.post().uri("/login").contentType(MediaType.APPLICATION_JSON).bodyValue("{\"username\":\"alice\"}")
                .exchange().expectStatus().isBadRequest().expectBody().jsonPath("$.code").isEqualTo("B-4000");
    }

    private WebTestClient.ResponseSpec login(String password) {
        return client.post().uri("/login").contentType(MediaType.APPLICATION_JSON)
                .bodyValue(java.util.Map.of("username", "alice", "password", password)).exchange();
    }
}
