package com.company.backend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SecurityConfigTest {
    @Autowired
    private SecurityConfig securityConfig;

    @Test
    void contextLoads() {
        assertThat(securityConfig).isNotNull();
    }
}