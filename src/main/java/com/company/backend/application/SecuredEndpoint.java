package com.company.backend.application;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecuredEndpoint {
    @GetMapping("/secured")
    @PreAuthorize("hasRole('USER')")
    public String secured() {
        return "Secured endpoint accessed";
    }
}