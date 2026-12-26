package com.kevin.security_gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
    @GetMapping("/api/secret")
public String secret() {
    return "Secret unlocked!";
}
}