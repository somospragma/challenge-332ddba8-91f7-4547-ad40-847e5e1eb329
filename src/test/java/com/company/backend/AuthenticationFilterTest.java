package com.company.backend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AuthenticationFilterTest {
    @Autowired
    private AuthenticationFilter authenticationFilter;

    @Test
    void contextLoads() {
        assertThat(authenticationFilter).isNotNull();
    }
}